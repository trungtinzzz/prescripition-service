package com.medhub.prescriptsvc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "prescription_medicine")
public class PrescriptionMedicineEntity extends AuditableEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(nullable = false)
  private UUID id;

  @ManyToOne
  @JoinColumn(name = "prescription_id", nullable = false)
  @NotNull
  private PrescriptionEntity prescription;

  @ManyToOne
  @JoinColumn(name = "medicine_id", nullable = false)
  @NotNull
  private MedicineEntity medicine;

  @Column(name = "quantity", nullable = false)
  @NotNull
  @Min(value = 1, message = "Quantity must be at least 1")
  private Integer quantity;

  @Column(name = "unit_price", nullable = false)
  @NotNull
  @Min(value = 0, message = "Unit price must be non-negative")
  private Double unitPrice;

  @Column(name = "subtotal", nullable = false)
  @NotNull
  @Min(value = 0, message = "Subtotal must be non-negative")
  private Double subtotal;
}

