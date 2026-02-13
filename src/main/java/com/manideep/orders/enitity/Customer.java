package com.manideep.orders.enitity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer extends BaseEntity {

  @NotBlank
  @Size(min = 2, max = 100)
  private String name;

  @NotBlank
  @Email
  @Column(nullable = false, unique = true)
  private String email;

  @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
  private List<Order> orders;
}
