package com.uber.RideHaling.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

public class RideException {
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public static class RideNotFoundException extends RuntimeException {
        public RideNotFoundException(String message) { super(message); }
    }

    @ResponseStatus(HttpStatus.CONFLICT)
    public static class InvalidRideStateException extends RuntimeException {
        public InvalidRideStateException(String message) { super(message); }
    }
}
