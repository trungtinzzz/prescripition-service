package com.medhub.prescriptsvc.domain.mapper;

import com.medhub.prescriptsvc.entity.MedicalProfileEntity;
import com.medhub.prescriptsvc.event.PatientProfileEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PatientProfileMapper {
  @Mapping(target = "id", source = "profileId")
  MedicalProfileEntity toMedicalProfileEntity(PatientProfileEvent event);
}
