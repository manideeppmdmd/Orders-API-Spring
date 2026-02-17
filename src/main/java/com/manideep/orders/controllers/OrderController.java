package com.manideep.orders.controllers;

import com.manideep.orders.DTOs.ApiResponse;
import com.manideep.orders.DTOs.CreateOrderRequestDTO;
import com.manideep.orders.DTOs.OrderResponseDTO;
import com.manideep.orders.constants.enums.OrderStatus;
import com.manideep.orders.services.IOrderService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

  private final IOrderService orderService;

  @PostMapping
  public ResponseEntity<ApiResponse<OrderResponseDTO>> postMethodName(
    @Valid @RequestBody CreateOrderRequestDTO dto
  ) {
    OrderResponseDTO saved = this.orderService.createOrder(dto);

    return ResponseEntity.status(HttpStatus.CREATED).body(
      ApiResponse.success(saved)
    );
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<OrderResponseDTO>> getOrderWithId(
    @Positive @PathVariable Long id
  ) {
    OrderResponseDTO order = this.orderService.getOrderByID(id);

    return ResponseEntity.status(HttpStatus.CREATED).body(
      ApiResponse.success(order)
    );
  }

  @PostMapping("/{id}/pay")
  public ResponseEntity<ApiResponse<OrderResponseDTO>> payOrder(
    @Positive @PathVariable Long id
  ) {
    OrderResponseDTO order = this.orderService.updateStatus(
      id,
      OrderStatus.PAID
    );

    return ResponseEntity.status(HttpStatus.ACCEPTED).body(
      ApiResponse.success(order)
    );
  }

  @PostMapping("/{id}/cancel")
  public ResponseEntity<ApiResponse<OrderResponseDTO>> cancelOrder(
    @Positive @PathVariable Long id
  ) {
    OrderResponseDTO order = this.orderService.updateStatus(
      id,
      OrderStatus.CANCELLED
    );

    return ResponseEntity.status(HttpStatus.ACCEPTED).body(
      ApiResponse.success(order)
    );
  }
}
