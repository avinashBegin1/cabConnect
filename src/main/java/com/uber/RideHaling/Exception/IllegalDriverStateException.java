package com.uber.RideHaling.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class IllegalDriverStateException extends RuntimeException {

    public IllegalDriverStateException(String message) {
        super(message);
    }
}
