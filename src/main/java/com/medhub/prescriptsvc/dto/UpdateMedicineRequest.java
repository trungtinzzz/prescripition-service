package com.medhub.prescriptsvc.dto;

import lombok.Data;

@Data
public class UpdateMedicineRequest {

  private String nameMed;
  private String desMed;
  private Long quantity;
  private Double price;
}
