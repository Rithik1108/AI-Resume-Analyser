package com.rithik.airesumeanalyser.Dto.response;

import com.rithik.airesumeanalyser.Enums.Role;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class UserResponse {

    private Long id;

    private String fullName;

    private String email;

    private Role role;

    private boolean verified;

    private String profilePicture;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}