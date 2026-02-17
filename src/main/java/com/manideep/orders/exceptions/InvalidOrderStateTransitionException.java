package com.manideep.orders.exceptions;

public class InvalidOrderStateTransitionException extends RuntimeException {

  public InvalidOrderStateTransitionException(String message) {
    super(message);
  }
}
