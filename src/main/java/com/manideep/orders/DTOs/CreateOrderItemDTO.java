package com.manideep.orders.DTOs;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

  @NotNull
  @Min(1)
  private Integer quantity;

  @NotNull
  @DecimalMin(value = "0.01")
  private BigDecimal unitPrice;
}
