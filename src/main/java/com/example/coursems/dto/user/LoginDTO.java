package com.example.coursems.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
public class LoginDTO {

    @NotBlank(message = "Username không được để trống")
    @Size(min = 6, max = 50, message = "Độ dài username nằm trong khoảng 6-50 kí tự")
    private String username;


    @NotBlank(message = "Password không được để trống")
    @Size(min = 6, message = "Password phải nhiều hơn 6 ký tự")
    private String password;
}
