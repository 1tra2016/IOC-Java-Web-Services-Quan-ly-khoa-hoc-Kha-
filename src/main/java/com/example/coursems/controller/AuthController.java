package com.example.coursems.controller;

import com.example.coursems.config.security.user.CustomUserDetails;
import com.example.coursems.mapper.UserMapper;
import com.example.coursems.service.IUserService;
import com.example.coursems.utils.SecurityUtils;
import jakarta.validation.Valid;
import com.example.coursems.dto.response.ApiResponse;
import com.example.coursems.dto.response.JwtResponse;
import com.example.coursems.dto.user.LoginDTO;
import com.example.coursems.dto.user.RegisterDTO;
import com.example.coursems.dto.user.UserResponse;
import com.example.coursems.service.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IAuthService authService;
    private final IUserService userService;
    private final UserMapper userMapper;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@RequestBody @Valid RegisterDTO dto) {
        return ResponseEntity.ok(ApiResponse.success(201,
                authService.register(dto),
                "Đăng ký thành công"
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<JwtResponse>> login(@RequestBody LoginDTO dto) {
        return ResponseEntity.ok(ApiResponse.success(200,
                authService.login(dto),
                "Đăng nhập thành công"
        ));
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> getMyProfile() {
        Integer userId = SecurityUtils.getCurrentUserId();
        return ResponseEntity.ok(ApiResponse.success(200,
                userMapper.toResponseDTO(userService.getUserById(userId)),
                "Đăng nhập thành công"
        ));
    }

    @PostMapping("/verify")
    public ResponseEntity<ApiResponse<?>> verify() {
        CustomUserDetails user = SecurityUtils.getCurrentUser();

        Map<String, Object> data = new HashMap<>();
        data.put("id", user.getId());
        data.put("username", user.getUsername());
        data.put("role", user.getRole());

        return ResponseEntity.ok(ApiResponse.success(200,
                data,
                "Verify token hoạt động ở mọi request"
        ));
    }
}
