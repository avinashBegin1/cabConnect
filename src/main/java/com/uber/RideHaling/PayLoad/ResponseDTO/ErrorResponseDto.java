package com.uber.RideHaling.PayLoad.ResponseDTO;

public class ErrorResponseDto {
    private String error;
    private String message;

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

    public ErrorResponseDto(String error, String message) {
        this.error = error;
        this.message = message;
    }
}
