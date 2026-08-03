package com.uber.RideHaling.PayLoad.RequestDTO;

import com.uber.RideHaling.Model.Enum.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequestDto {
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 4, message = "Password must be at least 8 characters")
    private String password;

    // Optional field, defaults to RIDER in controller if null
    private Role role;
}
