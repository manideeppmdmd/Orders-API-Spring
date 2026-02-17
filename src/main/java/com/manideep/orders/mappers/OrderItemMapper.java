package com.manideep.orders.mappers;

import com.manideep.orders.DTOs.CreateOrderItemDTO;
import com.manideep.orders.DTOs.OrderItemResponseDTO;
import com.manideep.orders.enitity.OrderItem;

public class OrderItemMapper {

  public static OrderItem toEntity(CreateOrderItemDTO dto) {
    return OrderItem.builder()
      .productName(dto.getProductName())
      .quantity(dto.getQuantity())
      .unitPrice(dto.getUnitPrice())
      .build();
  }

  public static OrderItemResponseDTO toDTO(OrderItem entity) {
    return OrderItemResponseDTO.builder()
      .productName(entity.getProductName())
      .quantity(entity.getQuantity())
      .unitPrice(entity.getUnitPrice())
      .build();
  }
}
