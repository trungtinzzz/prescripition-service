package com.medhub.prescriptsvc.controller;

import com.medhub.prescriptsvc.dto.CreateMedicineRequest;
import com.medhub.prescriptsvc.dto.UpdateMedicineRequest;
import com.medhub.prescriptsvc.entity.MedicineEntity;
import com.medhub.prescriptsvc.service.MedService;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping("/meds")
@RestController
public class MedController {
    @Autowired
    private MedService medService;

    @PostMapping
    public ResponseEntity<MedicineEntity> createMedicine(@RequestBody CreateMedicineRequest createMedicineRequest) {
        return ResponseEntity.ok(medService.createMedicine(createMedicineRequest));
    }

    @GetMapping
    public ResponseEntity<List<MedicineEntity>> getMedicine() {
        return ResponseEntity.ok(medService.getMedicine());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicineEntity> getMedicineById(@PathVariable UUID id) {
        MedicineEntity profile = medService.getMedicineById(id);
        return ResponseEntity.ok(profile);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicineEntity> updateMedicine(@PathVariable UUID id, @RequestBody UpdateMedicineRequest updateMedicineRequest) {
        MedicineEntity profile = medService.updateMedicine(id, updateMedicineRequest);
        return ResponseEntity.ok(profile);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMedicine(@PathVariable UUID id) {
        try {
            medService.deleteMedicineWithValidation(id);
            return ResponseEntity.noContent().build();
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(e.getMessage()));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    @Data
    @AllArgsConstructor
    private static class ErrorResponse {
        private String message;
    }

}
