package com.manideep.orders.services;

import com.manideep.orders.DTOs.CreateCustomerRequestDTO;
import com.manideep.orders.DTOs.CustomerResponseDTO;
import com.manideep.orders.enitity.Customer;
import com.manideep.orders.mappers.CustomerMapper;
import com.manideep.orders.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService implements ICustomerService {

  private final CustomerRepository customerRepository;

  @Override
  public CustomerResponseDTO createCustomer(CreateCustomerRequestDTO dto) {
    Customer saved = this.customerRepository.save(CustomerMapper.toEntity(dto));

    return CustomerMapper.toDTO(saved);
  }
}
