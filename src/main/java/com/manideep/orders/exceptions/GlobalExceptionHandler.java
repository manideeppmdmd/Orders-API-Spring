package com.manideep.orders.exceptions;

import com.manideep.orders.DTOs.ApiResponse;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiResponse<Void>> handleBodyValidation(
    MethodArgumentNotValidException ex
  ) {
    List<ApiError> errors = ex
      .getBindingResult()
      .getFieldErrors()
      .stream()
      .map(this::toApiError)
      .toList();

    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
      ApiResponse.error(errors)
    );
  }

  @ExceptionHandler(DataIntegrityViolationException.class)
  public ResponseEntity<ApiResponse<Void>> handleDataIntegrityViolation(
    DataIntegrityViolationException ex
  ) {
    String rawMessage = "";
    if (ex.getMostSpecificCause() != null) {
      rawMessage = ex.getMostSpecificCause().getMessage();
    } else if (ex.getMessage() != null) {
      rawMessage = ex.getMessage();
    }
    String message = rawMessage.toLowerCase();

    if (
      message.contains("duplicate entry") &&
      (message.contains("customer") || message.contains("email"))
    ) {
      return ResponseEntity.status(HttpStatus.CONFLICT).body(
        ApiResponse.error(
          List.of(
            new ApiError(
              "DUPLICATE_RESOURCE",
              "A customer with this email already exists",
              "email"
            )
          )
        )
      );
    }

    return ResponseEntity.status(HttpStatus.CONFLICT).body(
      ApiResponse.error(
        List.of(
          new ApiError(
            "DATA_INTEGRITY_VIOLATION",
            "Request violates database constraints",
            null
          )
        )
      )
    );
  }

  private ApiError toApiError(FieldError err) {
    String message = (err.getDefaultMessage() != null)
      ? err.getDefaultMessage()
      : "Invalid value";
    return ApiError.validation(err.getField(), message);
  }

  @ExceptionHandler(CustomerNotFoundException.class)
  public ResponseEntity<ApiResponse<Void>> handleCustomerNotFoundException(
    CustomerNotFoundException ex
  ) {
    ApiError error = new ApiError(
      "CUSTOMER NOT FOUND",
      ex.getMessage(),
      "customerId"
    );

    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
      ApiResponse.error(List.of(error))
    );
  }

  @ExceptionHandler(OrderNotFoundExceptions.class)
  public ResponseEntity<ApiResponse<Void>> handleOrderNotFoundException(
    OrderNotFoundExceptions ex
  ) {
    ApiError error = new ApiError("ORDER NOT FOUND", ex.getMessage(), "Id");

    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
      ApiResponse.error(List.of(error))
    );
  }

  @ExceptionHandler(InvalidOrderStateTransitionException.class)
  public ResponseEntity<
    ApiResponse<Void>
  > handleInvalidOrderStateTransitionException(
    InvalidOrderStateTransitionException ex
  ) {
    ApiError error = new ApiError("INVALID_ORDER_STATE", ex.getMessage(), null);

    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
      ApiResponse.error(List.of(error))
    );
  }
}
