package com.medhub.prescriptsvc.controller;

import com.medhub.prescriptsvc.dto.CreatePrescriptionRequest;
import com.medhub.prescriptsvc.dto.UpdatePrescriptionRequest;
import com.medhub.prescriptsvc.entity.PrescriptionEntity;
import com.medhub.prescriptsvc.service.PresService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequestMapping("/prescript")
@RestController
public class PresController {

    @Autowired
    private PresService prescriptionService;

    @PostMapping
    public ResponseEntity<PrescriptionEntity> createPrescription(@RequestHeader("X-User-Id") UUID doctorId, @Valid @RequestBody CreatePrescriptionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(prescriptionService.createPrescription(doctorId, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrescriptionEntity> getPrescription(@PathVariable UUID id) {
        return ResponseEntity.ok(prescriptionService.getPrescriptionById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PrescriptionEntity> updatePrescription(
            @PathVariable UUID id,
            @Valid @RequestBody UpdatePrescriptionRequest request) {
        return ResponseEntity.ok(prescriptionService.updatePrescription(id, request));
    }
    @PutMapping("/{id}/paid")
    public ResponseEntity<PrescriptionEntity> updatePrescriptionPaid(
            @PathVariable UUID id) {
        return ResponseEntity.ok(prescriptionService.updatePrescriptionPaid(id));
    }

    @PutMapping("/{id}/ready")
    public ResponseEntity<PrescriptionEntity> updatePrescriptionReady(
            @PathVariable UUID id) {
        return ResponseEntity.ok(prescriptionService.updatePrescriptionReady(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePrescription(@PathVariable UUID id) {
        prescriptionService.deletePrescription(id);
        return ResponseEntity.noContent().build();
    }

}
