package com.example.coursems.dto.user;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
@NoArgsConstructor
@AllArgsConstructor
public class RegisterDTO {

    @NotBlank(message = "Username không được để trống")
    @Size(min = 6, max = 50, message = "Độ dài username phải nằm trong khoảng 6-50 kí tự")
    private String username;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    private String email;

    @NotBlank(message = "Password không được để trống")
    @Size(min = 6, message = "Password phải nhiều hơn 6 ký tự")
    private String password;

    @NotBlank(message = "Full name không được để trống")
    @Size(min = 6, max = 100, message = "Độ dài fullname phải nằm trong khoảng 6-100 kí tự")
    private String fullName;
}
