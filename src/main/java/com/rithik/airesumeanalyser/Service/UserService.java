package com.rithik.airesumeanalyser.Service;

import com.rithik.airesumeanalyser.Dto.response.UserResponse;
import com.rithik.airesumeanalyser.Entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    UserResponse createUser(User user);

    UserResponse getUserById(Long id);

    Optional<UserResponse> getUserByEmail(String email);

    List<UserResponse> getAllUsers();

    UserResponse updateUser(Long id, User user);

    void deleteUser(Long id);

    boolean existsByEmail(String email);
}