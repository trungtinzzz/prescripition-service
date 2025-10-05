package com.medhub.prescriptsvc.service.Impl;

import com.medhub.prescriptsvc.dto.AddMedicineToPrescriptionRequest;
import com.medhub.prescriptsvc.dto.PrescriptionMedicineDetail;
import com.medhub.prescriptsvc.entity.MedicineEntity;
import com.medhub.prescriptsvc.entity.PrescriptionMedicineEntity;
import com.medhub.prescriptsvc.repository.PrescriptionMedicineRepository;
import com.medhub.prescriptsvc.service.MedService;
import com.medhub.prescriptsvc.service.PresMedService;
import com.medhub.prescriptsvc.service.PresService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PresMedServiceImpl implements PresMedService {

    @Autowired
    private PrescriptionMedicineRepository prescriptionMedicineRepository;

    @Autowired
    private MedService medicineService;

    @Autowired
    private PresService prescriptionService;

    // Add medicine to prescription
//    public PrescriptionMedicineEntity addMedicineToPrescription(UUID prescriptionId, AddMedicineToPrescriptionRequest request) {
//        // Validate prescription exists
//        prescriptionService.getPrescriptionById(prescriptionId);
//
//        // Validate medicine exists
//        medicineService.getMedicineById(request.getMedicineId());
//
//        PrescriptionMedicineEntity pm = new PrescriptionMedicineEntity();
//        pm.setIdPrescription(prescriptionId);
//        pm.setIDMedicine(request.getMedicineId());
//        pm.setQuantity(request.getQuantity());
//
//        PrescriptionMedicineEntity saved = prescriptionMedicineRepository.save(pm);
//
//        // Update prescription total
//        prescriptionService.updatePrescriptionTotal(prescriptionId);
//
//        return saved;
//    }

    // Remove medicine from prescription
//    public void removeMedicineFromPrescription(UUID prescriptionId, UUID medicineId) {
//        prescriptionMedicineRepository.deleteByIdPrescriptionAndIDMedicine(prescriptionId, medicineId);
//        // Update prescription total
//        prescriptionService.updatePrescriptionTotal(prescriptionId);
//    }

    // Update medicine quantity in prescription
//    public PrescriptionMedicineEntity updateMedicineQuantity(UUID prescriptionId, UUID medicineId, int newQuantity) {
//        PrescriptionMedicineEntity pm = prescriptionMedicineRepository.findByIdPrescriptionAndIDMedicine(prescriptionId, medicineId)
//                .orElseThrow(() -> new EntityNotFoundException("Medicine not found in prescription"));
//
//        pm.setQuantity(newQuantity);
//        PrescriptionMedicineEntity updated = prescriptionMedicineRepository.save(pm);
//
//        // Update prescription total
//        prescriptionService.updatePrescriptionTotal(prescriptionId);
//
//        return updated;
//    }

    // Get all medicines for a prescription
//    public List<PrescriptionMedicineDetail> getMedicinesForPrescription(UUID prescriptionId) {
//        List<PrescriptionMedicineEntity> pms = prescriptionMedicineRepository.findByIdPrescription(prescriptionId);
//
//        return pms.stream()
//                .map(pm -> {
//                    MedicineEntity medicine = medicineService.getMedicineById(pm.getIDMedicine());
//                    return new PrescriptionMedicineDetail(
//                            medicine.getIdMedicine(),
//                            medicine.getNameMed(),
//                            medicine.getPrice(),
//                            pm.getQuantity()
//                    );
//                })
//                .collect(Collectors.toList());
//    }
}
