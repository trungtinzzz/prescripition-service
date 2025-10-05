package com.medhub.prescriptsvc.entity;

import com.medhub.prescriptsvc.domain.PresStatus;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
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

@Getter
@Setter
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "prescription")
public class PrescriptionEntity extends AuditableEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(nullable = false)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  private MedicalProfileEntity patient;

  @ManyToOne(fetch = FetchType.LAZY)
  private DoctorProfileEntity doctor;

  @Column(name = "description")
  private String description;

  @Column(name = "payment")
  private String payment;

  @Column(name = "status", nullable = false)
  @Enumerated(EnumType.STRING)
  private PresStatus status;

  @Column(name = "total", nullable = false, columnDefinition = "DOUBLE DEFAULT 0")
  private Double total;

  @OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  @Builder.Default
  private List<PrescriptionMedicineEntity> prescriptionMedicines = new ArrayList<>();

  public void addMedicine(MedicineEntity medicine, Integer quantity, Double unitPrice) {
    var prescriptionMedicine = PrescriptionMedicineEntity.builder()
        .prescription(this)
        .medicine(medicine)
        .quantity(quantity)
        .unitPrice(unitPrice)
        .subtotal(quantity * unitPrice)
        .build();
    prescriptionMedicines.add(prescriptionMedicine);
  }

  public void removeMedicine(PrescriptionMedicineEntity prescriptionMedicine) {
    prescriptionMedicines.remove(prescriptionMedicine);
  }

  public Double calculateTotal() {
    return prescriptionMedicines.stream()
        .mapToDouble(PrescriptionMedicineEntity::getSubtotal)
        .sum();
  }
}
