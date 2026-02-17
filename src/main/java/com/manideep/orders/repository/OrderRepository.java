package com.manideep.orders.repository;

import com.manideep.orders.enitity.Order;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
  @Query(
    """
      select o from Order o
      join fetch o.customer
      left join fetch o.items
      where o.id = :id
    """
  )
  Optional<Order> findByIdWithCustomerAndItems(@Param("id") Long id);
}
