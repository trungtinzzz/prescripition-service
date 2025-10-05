package com.medhub.prescriptsvc.service;

import com.medhub.prescriptsvc.dto.CreatePrescriptionRequest;
import com.medhub.prescriptsvc.dto.UpdatePrescriptionRequest;
import com.medhub.prescriptsvc.entity.PrescriptionEntity;
import java.util.UUID;

public interface PresService {

  PrescriptionEntity getPrescriptionById(UUID prescriptionId);

  PrescriptionEntity createPrescription(UUID doctorId, CreatePrescriptionRequest request);

  PrescriptionEntity updatePrescription(UUID id, UpdatePrescriptionRequest request);

  void deletePrescription(UUID id);

  PrescriptionEntity updatePrescriptionPaid(UUID id);

  PrescriptionEntity updatePrescriptionReady(UUID id);
}
