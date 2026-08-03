package com.uber.RideHaling.Controller;

import com.uber.RideHaling.Model.Enum.Role;
import com.uber.RideHaling.PayLoad.RequestDTO.LoginRequestDto;
import com.uber.RideHaling.PayLoad.RequestDTO.RegisterRequestDto;
import com.uber.RideHaling.PayLoad.ResponseDTO.AuthResponseDto;
import com.uber.RideHaling.Service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/auth")
public class AuthController {
    @Autowired
    AuthService authService;

    /**
     *
     * @requestbody registerRequestDto
     * @return String token
     */

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDto> register(@Valid @RequestBody RegisterRequestDto registerRequestDto) {
        Role assignedRole = registerRequestDto.getRole() !=null? registerRequestDto.getRole() : Role.RIDER;
        String token =authService.register(registerRequestDto,assignedRole);
        return ResponseEntity.ok(new AuthResponseDto(token, "bearer"));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@Valid @RequestBody LoginRequestDto loginRequestDto) {
        String token =authService.login(loginRequestDto);
        return ResponseEntity.ok(new AuthResponseDto(token, "bearer"));
    }

}
