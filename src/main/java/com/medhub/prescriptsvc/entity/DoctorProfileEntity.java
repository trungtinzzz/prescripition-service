package com.medhub.prescriptsvc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "doctor_profile")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorProfileEntity extends AuditableEntity {

  @Id
  @Column(nullable = false)
  @JdbcTypeCode(SqlTypes.VARCHAR)
  private UUID id;

  @Column(length = 125, nullable = false)
  private String name;

  @Column(name = "faculty_id", nullable = false)
  private Integer facultyId;

  @Column(name = "email", nullable = false, unique = true)
  @JdbcTypeCode(SqlTypes.VARCHAR)
  private String email;

}