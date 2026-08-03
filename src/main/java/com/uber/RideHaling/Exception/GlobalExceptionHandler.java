package com.uber.RideHaling.Exception;

import com.uber.RideHaling.PayLoad.ResponseDTO.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // 1. Catching the Race Condition (The Double Booking)
    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public ResponseEntity<ErrorResponseDto> handleOptimisticLockingFailure(ObjectOptimisticLockingFailureException ex) {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                "RIDE_ALREADY_TAKEN",
                "Another driver accepted this ride just before you did."
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    // 2. Catching our Custom State Machine Violations
    @ExceptionHandler(RideException.InvalidRideStateException.class)
    public ResponseEntity<ErrorResponseDto> handleInvalidRideState(RideException.InvalidRideStateException ex) {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                "INVALID_STATE",
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    // 3. Catching Not Found Errors
    @ExceptionHandler(RideException.RideNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleRideNotFound(RideException.RideNotFoundException ex) {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                "NOT_FOUND",
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    // 4. Catching Security/Ownership Violations
    @ExceptionHandler(SecurityException.class)
    public ResponseEntity<ErrorResponseDto> handleSecurityException(SecurityException ex) {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                "UNAUTHORIZED_ACTION",
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
    }
}
