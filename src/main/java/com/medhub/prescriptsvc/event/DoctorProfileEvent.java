package com.medhub.prescriptsvc.event;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorProfileEvent {
  private UUID id;
  private String name;
  private Integer facultyId;
  private String email;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
}
