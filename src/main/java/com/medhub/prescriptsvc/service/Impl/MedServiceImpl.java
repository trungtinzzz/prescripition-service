package com.medhub.prescriptsvc.service.Impl;

import com.medhub.prescriptsvc.dto.CreateMedicineRequest;
import com.medhub.prescriptsvc.dto.UpdateMedicineRequest;
import com.medhub.prescriptsvc.entity.MedicineEntity;
import com.medhub.prescriptsvc.repository.MedicineRepository;
import com.medhub.prescriptsvc.repository.PrescriptionMedicineRepository;
import com.medhub.prescriptsvc.service.MedService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MedServiceImpl implements MedService {

    @Autowired
    private MedicineRepository medicineRepository;

    @Autowired
    private PrescriptionMedicineRepository prescriptionMedicineRepository;

    // CREATE
    public MedicineEntity createMedicine(CreateMedicineRequest request) {
        MedicineEntity medicine = MedicineEntity.builder()
                .name(request.getNameMed())
                .description(request.getDesMed())
                .stock(request.getQuantity())
                .unitPrice(request.getPrice())
                .build();

        return medicineRepository.save(medicine);
    }

    // READ
    public MedicineEntity getMedicineById(UUID id) {
        return medicineRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Medicine not found with id: " + id));
    }

    @Override
    public List<MedicineEntity> getMedicine() {
        return medicineRepository.findAll();
    }

    // DONT USE, NEED DISCUSS
    public List<MedicineEntity> searchMedicines(String name, String description) {
        if (name != null && description != null) {
            return medicineRepository.findByNameContainingAndDescriptionContaining(name, description);
        } else if (name != null) {
            return medicineRepository.findByNameContaining(name);
        } else if (description != null) {
            return medicineRepository.findByDescriptionContaining(description);
        }
        return medicineRepository.findAll();
    }

    // UPDATE
    public MedicineEntity updateMedicine(UUID id, UpdateMedicineRequest request) {
        MedicineEntity existing = getMedicineById(id);

        if (request.getNameMed() != null) {
            existing.setName(request.getNameMed());
        }
        if (request.getDesMed() != null) {
            existing.setDescription(request.getDesMed());
        }
        if (request.getQuantity() != null) {
            existing.setStock(request.getQuantity());
        }
        if (request.getPrice() != null) {
            existing.setUnitPrice(request.getPrice());
        }

        return medicineRepository.save(existing);
    }

    // DELETE
    public void deleteMedicineWithValidation(UUID medicineId) {
        // 1. Check if the medicine exists
        MedicineEntity medicine = medicineRepository.findById(medicineId)
                .orElseThrow(() -> new EntityNotFoundException("Medicine does not exist with ID: " + medicineId));

        // 2. Check if the medicine is used in any prescriptions
        if (prescriptionMedicineRepository.existsByMedicineId(medicineId)) {
            throw new IllegalStateException(
                    "Cannot delete medicine [" + medicine.getName() + "] because it has been used in prescription");
        }

        // 3. Perform delete if no constraint
        medicineRepository.delete(medicine);
    }

    //Helper Method
    public List<MedicineEntity> getMedicinesByIds(List<UUID> medicineIds) {
        return medicineRepository.findByIdIn(medicineIds);
    }
}
