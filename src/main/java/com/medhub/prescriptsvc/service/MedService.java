package com.medhub.prescriptsvc.service;

import com.medhub.prescriptsvc.dto.CreateMedicineRequest;
import com.medhub.prescriptsvc.dto.UpdateMedicineRequest;
import com.medhub.prescriptsvc.entity.MedicineEntity;
import jakarta.validation.constraints.NotNull;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public interface MedService {

    MedicineEntity getMedicineById(@NotNull UUID medicineId);

    List<MedicineEntity> getMedicine();

    MedicineEntity createMedicine(CreateMedicineRequest createMedicineRequest);

    MedicineEntity updateMedicine(UUID id, UpdateMedicineRequest updateMedicineRequest);

    void deleteMedicineWithValidation(UUID id);

    public List<MedicineEntity> getMedicinesByIds(List<UUID> medicineIds);
}
