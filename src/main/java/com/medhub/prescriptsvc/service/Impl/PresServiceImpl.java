package com.medhub.prescriptsvc.service.Impl;

import com.medhub.prescriptsvc.domain.PresStatus;
import com.medhub.prescriptsvc.dto.CreatePrescriptionRequest;
import com.medhub.prescriptsvc.dto.PrescriptionMedicineRequest;
import com.medhub.prescriptsvc.dto.UpdatePrescriptionRequest;
import com.medhub.prescriptsvc.entity.MedicineEntity;
import com.medhub.prescriptsvc.entity.PrescriptionEntity;
import com.medhub.prescriptsvc.entity.PrescriptionMedicineEntity;
import com.medhub.prescriptsvc.repository.DoctorProfileRepository;
import com.medhub.prescriptsvc.repository.MedicalProfileRepository;
import com.medhub.prescriptsvc.repository.MedicineRepository;
import com.medhub.prescriptsvc.repository.PrescriptionMedicineRepository;
import com.medhub.prescriptsvc.repository.PrescriptionRepository;
import com.medhub.prescriptsvc.service.MedService;
import com.medhub.prescriptsvc.service.PresService;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Log4j2
@RequiredArgsConstructor
@Service
public class PresServiceImpl implements PresService {

  private final PrescriptionRepository prescriptionRepository;
  private final MedicineRepository medicineRepository;
  private final PrescriptionMedicineRepository prescriptionMedicineRepository;
  private final MedicalProfileRepository medicalProfileRepository;
  private final DoctorProfileRepository doctorProfileRepository;

  @Autowired
  private MedService medicineService;

  // CREATE
  public PrescriptionEntity createPrescription(UUID doctorId, CreatePrescriptionRequest request) {

    var patient = medicalProfileRepository.findByEmail(request.getPatientEmail())
        .orElseThrow(() -> new EntityNotFoundException("Patient not found with email: " + request.getPatientEmail()));

    var doctor = doctorProfileRepository.findById(doctorId)
        .orElseThrow(() -> new EntityNotFoundException("Doctor not found with id: " + doctorId));

    // Check the quantity of medicine before creating the order
    validateMedicineQuantities(request.getMedicines());

    PrescriptionEntity prescription = PrescriptionEntity.builder()
        .patient(patient)
        .doctor(doctor)
        .description(request.getDescription())
        .payment(request.getPayment())
        .status(PresStatus.PENDING)
        .total(0.0)
        .build();

    PrescriptionEntity savedPrescription = prescriptionRepository.save(prescription);

    updatePrescriptionMedicines(savedPrescription.getId(), request.getMedicines());
    return updatePrescriptionTotal(savedPrescription.getId());
  }

  // READ
  public PrescriptionEntity getPrescriptionById(UUID id) {
    return prescriptionRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Prescription not found with id: " + id));
  }

  public List<PrescriptionEntity> getAllPrescriptions() {
    return prescriptionRepository.findAll();
  }

  public List<PrescriptionEntity> getPrescriptionsByPatient(UUID patientId) {
    return prescriptionRepository.findByPatientId(patientId);
  }

  // UPDATE
  public PrescriptionEntity updatePrescription(UUID id, UpdatePrescriptionRequest request) {

    // Check the quantity of medicine before creating the order
    validateMedicineQuantities(request.getMedicines());

    PrescriptionEntity existing = new PrescriptionEntity();
    existing.setDescription(request.getDescription());
    existing.setPayment(request.getPayment());
    existing.setStatus(request.getStatus());

    // Update medicines if provided
    if (request.getMedicines() != null) {
      updatePrescriptionMedicines(id, request.getMedicines());
      updatePrescriptionTotal(id);
    }

    return prescriptionRepository.save(existing);
  }

  //Update Status paid for Prescription
  public PrescriptionEntity updatePrescriptionPaid(UUID id) {
    PrescriptionEntity existing = getPrescriptionById(id);
    if (Objects.equals(existing.getStatus().toString(), "PAID")) {
      throw new RuntimeException("Prescription already paid");
    }
    existing.setStatus(PresStatus.PAID);
    prescriptionRepository.save(existing);

    // Call method to update medicine quantity
    updateMedicineQuantitiesForPaidPrescriptions(id);

    return existing;
  }

  public PrescriptionEntity updatePrescriptionReady(UUID id) {
    PrescriptionEntity existing = getPrescriptionById(id);
    if (Objects.equals(existing.getStatus().toString(), "READY")) {
      throw new RuntimeException("Prescription already ready");
    }
    existing.setStatus(PresStatus.READY);
    prescriptionRepository.save(existing);

    // Call method to update medicine quantity
    updateMedicineQuantitiesForPaidPrescriptions(id);

    return existing;
  }

  // DELETE
  public void deletePrescription(UUID id) {
    // First delete all prescription medicines
    prescriptionMedicineRepository.deleteByPrescriptionId(id);
    // Then delete the prescription
    prescriptionRepository.deleteById(id);
  }

  // Helper methods
  private void updatePrescriptionMedicines(UUID prescriptionId, List<PrescriptionMedicineRequest> medicines) {
    // First remove existing medicines
    prescriptionMedicineRepository.deleteByPrescriptionId(prescriptionId);

    // Get prescription entity
    PrescriptionEntity prescription = getPrescriptionById(prescriptionId);

    // Add new medicines
    for (PrescriptionMedicineRequest medicineRequest : medicines) {
      MedicineEntity medicine = medicineService.getMedicineById(medicineRequest.getMedicineId());

      PrescriptionMedicineEntity pm = PrescriptionMedicineEntity.builder()
          .prescription(prescription)
          .medicine(medicine)
          .quantity(medicineRequest.getQuantity())
          .unitPrice(medicine.getUnitPrice())
          .subtotal(medicineRequest.getQuantity() * medicine.getUnitPrice())
          .build();
      prescriptionMedicineRepository.save(pm);
    }
  }

  private PrescriptionEntity updatePrescriptionTotal(UUID prescriptionId) {
    List<PrescriptionMedicineEntity> pms = prescriptionMedicineRepository.findByPrescriptionId(prescriptionId);
    double total = pms.stream()
        .mapToDouble(PrescriptionMedicineEntity::getSubtotal)
        .sum();

    PrescriptionEntity prescription = getPrescriptionById(prescriptionId);
    prescription.setTotal(total);
    return prescriptionRepository.save(prescription);
  }

  private void updateMedicineQuantitiesForPaidPrescriptions(UUID prescriptionId) {
    PrescriptionEntity prescription = prescriptionRepository.findById(prescriptionId)
        .orElseThrow(() -> new EntityNotFoundException("Prescription not found"));

    if (!prescription.getStatus().equals(PresStatus.PAID)) {
      throw new IllegalStateException("Prescription is not in PAID status");
    }

    List<PrescriptionMedicineEntity> prescriptionMedicines =
        prescriptionMedicineRepository.findByPrescriptionId(prescriptionId);

    for (PrescriptionMedicineEntity pm : prescriptionMedicines) {
      MedicineEntity medicine = pm.getMedicine();

      // If not enough quantity
      if (medicine.getStock() < pm.getQuantity()) {
        throw new IllegalStateException(
            "Not enough stock for medicine: " + medicine.getName() +
                ". Required: " + pm.getQuantity() + ", Available: " + medicine.getStock());
      }

      medicine.setStock(medicine.getStock() - pm.getQuantity());
      medicineRepository.save(medicine);
    }
  }

  private void validateMedicineQuantities(List<PrescriptionMedicineRequest> medicines) {
    if (medicines == null || medicines.isEmpty()) {
      return; // No need to check if there is no medicine
    }

    for (PrescriptionMedicineRequest medicineRequest : medicines) {
      MedicineEntity medicine = medicineRepository.findById(medicineRequest.getMedicineId())
          .orElseThrow(() -> new EntityNotFoundException(
              "Medicine not found with id: " + medicineRequest.getMedicineId()));

      if (medicine.getStock() < medicineRequest.getQuantity()) {
        throw new IllegalStateException(
            "Not enough stock for medicine: " + medicine.getName() +
                ". Required: " + medicineRequest.getQuantity() +
                ", Available: " + medicine.getStock());
      }
    }
  }
}
