package com.medhub.prescriptsvc.repository;

import com.medhub.prescriptsvc.entity.DoctorProfileEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorProfileRepository extends JpaRepository<DoctorProfileEntity, UUID> {

}
