package com.medhub.prescriptsvc.repository;

import com.medhub.prescriptsvc.entity.PrescriptionMedicineEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PrescriptionMedicineRepository extends JpaRepository<PrescriptionMedicineEntity, UUID> {
    List<PrescriptionMedicineEntity> findByPrescriptionId(UUID prescriptionId);
    void deleteByPrescriptionId(UUID prescriptionId);
    boolean existsByMedicineId(UUID medicineId);
    void deleteByPrescriptionIdAndMedicineId(UUID prescriptionId, UUID medicineId);
    Optional<PrescriptionMedicineEntity> findByPrescriptionIdAndMedicineId(UUID prescriptionId, UUID medicineId);
}
