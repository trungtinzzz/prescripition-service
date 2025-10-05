package com.medhub.prescriptsvc.dto;

import com.medhub.prescriptsvc.domain.PresStatus;
import lombok.Data;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Data
public class UpdatePrescriptionRequest {
    private String description;
    private String payment;
    private String room;
    private PresStatus status;
    private List<PrescriptionMedicineRequest> medicines;
}
