package com.medhub.prescriptsvc.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class CreatePrescriptionRequest {
    @NotBlank
    private String patientEmail;

    @NotNull
    private UUID docID;

    private String description;
    private String payment;
    private String room;
    @NotEmpty
    private List<PrescriptionMedicineRequest> medicines;
}
