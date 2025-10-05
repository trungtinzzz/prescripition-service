package com.medhub.prescriptsvc.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class PrescriptionMedicineDetail {
    private UUID medicineId;
    private String medicineName;
    private Double price;
    private Integer quantity;
}
