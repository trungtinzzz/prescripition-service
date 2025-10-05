package com.medhub.prescriptsvc.domain.mapper;

import com.medhub.prescriptsvc.entity.DoctorProfileEntity;
import com.medhub.prescriptsvc.event.DoctorProfileEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DoctorProfileMapper {
  @Mapping(target = "id", source = "id")
  DoctorProfileEntity toDoctorProfileEntity(DoctorProfileEvent event);
}
