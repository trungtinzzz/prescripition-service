package com.medhub.prescriptsvc.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateMedicineRequest {
    @NotBlank
    private String nameMed;

    private String desMed;

    @Min(0)
    private Long quantity;

    @DecimalMin("0.0")
    private Double price;
}
