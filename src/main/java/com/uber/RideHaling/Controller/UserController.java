package com.uber.RideHaling.Controller;

import com.uber.RideHaling.Model.User;
import com.uber.RideHaling.PayLoad.ResponseDTO.UserProfileDto;
import com.uber.RideHaling.Security.JwtUtil;
import com.uber.RideHaling.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    @Autowired
    private AuthService authService;
    @Autowired
    private JwtUtil jwtUtil;
    @GetMapping("/profile")
    public ResponseEntity<UserProfileDto> getUser(@RequestHeader("Authorization") String authHeader)
    {
        String token =authHeader.substring(7);
        String userIdString = jwtUtil.extractAllClaims(token).get("userId").toString();
        UUID secureUserId=UUID.fromString(userIdString);
        UserProfileDto response=authService.getUserProfile(secureUserId);
        return ResponseEntity.ok(response);
    }
}
