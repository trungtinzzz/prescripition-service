package com.medhub.prescriptsvc.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class AddMedicineToPrescriptionRequest {
    @NotNull
    private UUID medicineId;

    @Min(1)
    private Integer quantity;
}
