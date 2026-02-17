package com.manideep.orders.services;

import com.manideep.orders.DTOs.CreateCustomerRequestDTO;
import com.manideep.orders.DTOs.CustomerResponseDTO;

public interface ICustomerService {
  CustomerResponseDTO createCustomer(CreateCustomerRequestDTO dto);
}
