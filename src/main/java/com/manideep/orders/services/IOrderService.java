package com.manideep.orders.services;

import com.manideep.orders.DTOs.CreateOrderRequestDTO;
import com.manideep.orders.DTOs.OrderResponseDTO;
import com.manideep.orders.constants.enums.OrderStatus;

public interface IOrderService {
  OrderResponseDTO createOrder(CreateOrderRequestDTO dto);

  OrderResponseDTO getOrderByID(Long id);

  OrderResponseDTO updateStatus(Long id, OrderStatus status);
}
