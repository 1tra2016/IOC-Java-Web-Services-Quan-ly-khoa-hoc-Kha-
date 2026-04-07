package com.example.coursems.dto.user;

import com.example.coursems.entity.enums.Role;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponse {

    private Integer userId;
    private String username;
    private String email;
    private String fullName;
    private Role role;

    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
