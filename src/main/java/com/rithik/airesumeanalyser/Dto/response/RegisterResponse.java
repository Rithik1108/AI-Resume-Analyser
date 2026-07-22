package com.rithik.airesumeanalyser.Dto.response;

import com.rithik.airesumeanalyser.Enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class RegisterResponse {

    private Long id;

    private String fullName;

    private String email;

    private Role role;

    private String message;
}