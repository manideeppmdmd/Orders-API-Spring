package com.manideep.orders.services;

import com.manideep.orders.DTOs.CreateOrderRequestDTO;
import com.manideep.orders.DTOs.OrderResponseDTO;
import com.manideep.orders.constants.enums.OrderStatus;
import com.manideep.orders.enitity.Customer;
import com.manideep.orders.enitity.Order;
import com.manideep.orders.enitity.OrderItem;
import com.manideep.orders.exceptions.CustomerNotFoundException;
import com.manideep.orders.exceptions.InvalidOrderStateTransitionException;
import com.manideep.orders.exceptions.OrderNotFoundExceptions;
import com.manideep.orders.mappers.OrderItemMapper;
import com.manideep.orders.mappers.OrderMapper;
import com.manideep.orders.repository.CustomerRepository;
import com.manideep.orders.repository.OrderRepository;
import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderService implements IOrderService {

  private final CustomerRepository customerRepository;
  private final OrderRepository orderRepository;

  /**  
   * Set back-reference whenever you build/update a bidirectional relationship in memory before saving.

  For your case:

  Order (parent) ↔ OrderItem (child)
  OrderItem.order owns the FK (order_id), so this side must be set.
  Do it right after creating/mapping OrderItems and before save(order):

  items.forEach(item -> item.setOrder(order));
  order.setItems(items);
  orderRepository.save(order);
  Rule of thumb:

  Always set both sides in code for consistency (parent.setChildren(...) and child.setParent(parent)).
  Mandatory when child FK is non-null (nullable = false) or you’ll hit integrity violations. 
  */
  @Override
  @Transactional
  public OrderResponseDTO createOrder(CreateOrderRequestDTO dto) {
    Customer customer = this.customerRepository.findById(
      dto.getCustomerId()
    ).orElseThrow(() ->
      new CustomerNotFoundException(
        "Customer with Id: " + dto.getCustomerId() + " not found!"
      )
    );

    Order order = new Order();
    order.setCustomer(customer);
    order.setStatus(OrderStatus.CREATED);

    List<OrderItem> items = dto
      .getItems()
      .stream()
      .map(OrderItemMapper::toEntity)
      .toList();

    items.forEach(item -> item.setOrder(order));

    BigDecimal total = items
      .stream()
      .map(item ->
        item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity()))
      )
      .reduce(BigDecimal.ZERO, BigDecimal::add);

    order.setItems(items);
    order.setTotalAmount(total);
    order.setStatus(OrderStatus.CREATED);

    Order saved = this.orderRepository.save(order);
    return OrderMapper.toDTO(saved);
  }

  @Override
  public OrderResponseDTO getOrderByID(Long id) {
    Order order = this.orderRepository.findByIdWithCustomerAndItems(
      id
    ).orElseThrow(() ->
      new OrderNotFoundExceptions("No order found with Id:" + id)
    );

    return OrderMapper.toDTO(order);
  }

  @Override
  public OrderResponseDTO updateStatus(Long id, OrderStatus status) {
    Order order = this.orderRepository.findById(id).orElseThrow(() ->
      new OrderNotFoundExceptions("No order found with Id:" + id)
    );

    switch (order.getStatus()) {
      case PAID -> throw new InvalidOrderStateTransitionException(
        "Already paid!"
      );
      case CANCELLED -> throw new InvalidOrderStateTransitionException(
        "Already cancelled!"
      );
      case CREATED -> throw new InvalidOrderStateTransitionException(
        "Invalid status update!"
      );
    }

    order.setStatus(status);
    Order saved = this.orderRepository.save(order);

    return OrderMapper.toDTO(saved);
  }
}
