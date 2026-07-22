package com.rithik.airesumeanalyser.Controller;

import com.rithik.airesumeanalyser.Dto.request.LoginRequest;
import com.rithik.airesumeanalyser.Dto.request.RegisterRequest;
import com.rithik.airesumeanalyser.Dto.response.LoginResponse;
import com.rithik.airesumeanalyser.Dto.response.RegisterResponse;
import com.rithik.airesumeanalyser.Security.Service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody RegisterRequest request
    ) {

        RegisterResponse response = authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request
    ) {

        LoginResponse response = authService.login(request);

        return ResponseEntity.ok(response);
    }
}