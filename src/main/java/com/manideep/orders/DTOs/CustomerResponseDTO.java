package com.manideep.orders.DTOs;

import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerResponseDTO {

  private long id;

  private String name;

  private String email;

  private Instant createdAt;

  private Instant updatedAt;
}
