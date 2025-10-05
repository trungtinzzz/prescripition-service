package com.medhub.prescriptsvc.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "medicine")
public class MedicineEntity extends AuditableEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(nullable = false)
  private UUID id;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "description")
  private String description;

  @Column(name = "stock", nullable = false, columnDefinition = "BIGINT DEFAULT 0")
  @JdbcTypeCode(SqlTypes.BIGINT)
  private Long stock;

  @Column(name = "unit_price", nullable = false, columnDefinition = "DOUBLE DEFAULT 0")
  private Double unitPrice;

  @JsonIgnore
  @OneToMany(mappedBy = "medicine", fetch = FetchType.LAZY)
  @Builder.Default
  private List<PrescriptionMedicineEntity> prescriptionMedicines = new ArrayList<>();
}
