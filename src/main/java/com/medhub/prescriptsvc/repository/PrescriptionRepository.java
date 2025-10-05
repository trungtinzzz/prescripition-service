package com.medhub.prescriptsvc.repository;

import com.medhub.prescriptsvc.entity.PrescriptionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PrescriptionRepository extends JpaRepository<PrescriptionEntity, UUID> {
    List<PrescriptionEntity> findByPatientId(UUID patientId);

    List<PrescriptionEntity> findByStatus(String paid);
}