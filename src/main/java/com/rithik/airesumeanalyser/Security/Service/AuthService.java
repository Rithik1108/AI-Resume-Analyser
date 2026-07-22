package com.rithik.airesumeanalyser.Security.Service;

import com.rithik.airesumeanalyser.Dto.request.LoginRequest;
import com.rithik.airesumeanalyser.Dto.request.RegisterRequest;
import com.rithik.airesumeanalyser.Dto.response.LoginResponse;
import com.rithik.airesumeanalyser.Dto.response.RegisterResponse;

public interface AuthService {

    RegisterResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);
}
