package com.manideep.orders.mappers;

import com.manideep.orders.DTOs.OrderResponseDTO;
import com.manideep.orders.enitity.Order;

public class OrderMapper {

  public static OrderResponseDTO toDTO(Order entity) {
    return OrderResponseDTO.builder()
      .id(entity.getId())
      .status(entity.getStatus())
      .totalAmount(entity.getTotalAmount())
      .customer(CustomerMapper.toDTO(entity.getCustomer()))
      .items(entity.getItems().stream().map(OrderItemMapper::toDTO).toList())
      .createdAt(entity.getCreatedAt())
      .updatedAt(entity.getUpdatedAt())
      .build();
  }
}
