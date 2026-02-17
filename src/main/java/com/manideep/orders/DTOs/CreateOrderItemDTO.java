package com.manideep.orders.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderItemDTO {

  @NotBlank
  private String productName;

  @Positive
  private Integer quantity;

  @Positive
  private BigDecimal unitPrice;
}
