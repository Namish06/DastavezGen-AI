package com.dastavezgen.controller;

import com.dastavezgen.dto.request.LoginRequest;
import com.dastavezgen.dto.request.RegisterRequest;
import com.dastavezgen.dto.response.LoginResponse;
import com.dastavezgen.dto.response.RegisterResponse;
import com.dastavezgen.service.UserService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public RegisterResponse register(@Valid @RequestBody RegisterRequest request) {

        userService.registerUser(request);

        return new RegisterResponse("User Registered Successfully");
    }
    @PostMapping("/login")
    public LoginResponse login(
            @Valid @RequestBody LoginRequest request) {

        String token = userService.loginUser(request);

        return new LoginResponse(
                "Login Successful",
                token
        );
    }
}