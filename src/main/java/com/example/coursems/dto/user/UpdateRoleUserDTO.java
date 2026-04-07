package com.example.coursems.dto.user;

import com.example.coursems.entity.enums.Role;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
public class UpdateRoleUserDTO {
    @NotNull(message = "Role không được để trống")
    private Role role;
}
