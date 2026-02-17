package com.manideep.orders.controllers;

import com.manideep.orders.DTOs.ApiResponse;
import com.manideep.orders.DTOs.CreateCustomerRequestDTO;
import com.manideep.orders.DTOs.CustomerResponseDTO;
import com.manideep.orders.services.ICustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

  private final ICustomerService customerService;

  @PostMapping
  public ResponseEntity<ApiResponse<CustomerResponseDTO>> createCustomer(
    @Valid @RequestBody CreateCustomerRequestDTO dto
  ) {
    CustomerResponseDTO saved = this.customerService.createCustomer(dto);

    return ResponseEntity.status(HttpStatus.CREATED).body(
      ApiResponse.success(saved)
    );
  }
}
