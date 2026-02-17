package com.manideep.orders.DTOs;

import com.manideep.orders.constants.enums.OrderStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponseDTO {

  private Long id;

  private OrderStatus status;

  private BigDecimal totalAmount;

  private CustomerResponseDTO customer;

  private List<OrderItemResponseDTO> items;

  private Instant createdAt;

  private Instant updatedAt;
}
