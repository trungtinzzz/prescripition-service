package com.medhub.prescriptsvc.repository;

import com.medhub.prescriptsvc.entity.MedicineEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MedicineRepository extends JpaRepository<MedicineEntity, UUID> {
    List<MedicineEntity> findByNameContaining(String name);
    List<MedicineEntity> findByDescriptionContaining(String description);
    List<MedicineEntity> findByNameContainingAndDescriptionContaining(String name, String description);
    List<MedicineEntity> findByIdIn(List<UUID> medicineIds);
}