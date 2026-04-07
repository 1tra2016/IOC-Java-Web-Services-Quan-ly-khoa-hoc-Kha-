package com.example.coursems.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ChangePasswordUserDTO {
    @NotBlank(message = "OldPassword không được để trống")
    @Size(min = 6, message = "Password phải nhiều hơn 6 ký tự")
    private String oldPassword;
    @NotBlank(message = "NewPassword không được để trống")
    @Size(min = 6, message = "Password phải nhiều hơn 6 ký tự")
    private String newPassword;
    @NotBlank(message = "ConfirmPassword không được để trống")
    @Size(min = 6, message = "Password phải nhiều hơn 6 ký tự")
    private String confirmPassword;
}