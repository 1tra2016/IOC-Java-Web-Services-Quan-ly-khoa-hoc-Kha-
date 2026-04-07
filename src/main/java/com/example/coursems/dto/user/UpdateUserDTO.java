package com.example.coursems.dto.user;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
public class UpdateUserDTO {

    @NotBlank(message = "Username không được để trống")
    @Size(min = 6, max = 50, message = "Độ dài username nằm trong khoảng 6-50 kí tự")
    private String username;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    private String email;

    @NotBlank(message = "Full name không được để trống")
    @Column(nullable = false, length = 100, name = "full_name")
    @Size(min = 6, max = 100, message = "Độ dài nằm trong khoảng 6-100 kí tự")
    private String fullName;
}
