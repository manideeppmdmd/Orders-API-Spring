package com.manideep.orders.mappers;

import com.manideep.orders.DTOs.CreateCustomerRequestDTO;
import com.manideep.orders.DTOs.CustomerResponseDTO;
import com.manideep.orders.enitity.Customer;

public class CustomerMapper {

  public static Customer toEntity(CreateCustomerRequestDTO dto) {
    return Customer.builder().name(dto.getName()).email(dto.getEmail()).build();
  }

  public static CustomerResponseDTO toDTO(Customer entity) {
    return CustomerResponseDTO.builder()
      .id(entity.getId())
      .name(entity.getName())
      .email(entity.getEmail())
      .createdAt(entity.getCreatedAt())
      .updatedAt(entity.getUpdatedAt())
      .build();
  }
}
