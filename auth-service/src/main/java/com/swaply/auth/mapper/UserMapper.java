package com.swaply.auth.mapper;

import com.swaply.auth.dto.RegisterRequest;
import com.swaply.auth.model.UserRole;
import com.swaply.auth.model.User;

public class UserMapper {

    public static User toEntity(RegisterRequest request) {
        return User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .username(request.getUsername())
                .password(request.getPassword())
                .role(UserRole.USER) // default role as USER
                .build();
    }
}
