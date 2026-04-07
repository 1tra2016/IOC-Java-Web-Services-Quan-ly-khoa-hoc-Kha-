package com.example.coursems.controller;

import com.example.coursems.dto.course.CourseResponse;
import com.example.coursems.dto.response.ApiResponse;
import com.example.coursems.dto.response.PageResponse;
import com.example.coursems.dto.user.*;
import com.example.coursems.entity.User;
import com.example.coursems.entity.enums.Role;
import com.example.coursems.mapper.ResponseMapper;
import com.example.coursems.mapper.UserMapper;
import com.example.coursems.service.IUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final IUserService userService;
    private final ResponseMapper responseMapper;
    private final UserMapper userMapper;

    // ================= ADMIN =================

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<UserResponse>>> getAllUsers(
            @PageableDefault(size = 10, sort = "userId")
            Pageable pageable,
            @RequestParam(required = false) Role role,
            @RequestParam(required = false) Boolean status
    ) {
        Page<User> users = userService.getAllUsers(pageable, role, status);
        PageResponse<UserResponse> pageResponse = responseMapper.buildPageResponse(users, userMapper::toResponseDTO);
        return ResponseEntity.ok(ApiResponse.success(
                200,
                pageResponse,
                "Đã lấy danh sách user thành công"
        ));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable Integer userId) {
        User user = userService.getUserById(userId);
        return ResponseEntity.ok(ApiResponse.success(
                200,
                userMapper.toResponseDTO(user),
                "Đã lấy thông tin user thành công"
        ));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<String>> deleteUser(@PathVariable Integer userId) {
        userService.deleteUser(userId);
        return ResponseEntity.ok(ApiResponse.success(
                200,
                "Xóa user thành công"
        ));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{userId}/role")
    public ResponseEntity<ApiResponse<String>> updateRole(
            @PathVariable Integer userId,
            @RequestBody @Valid UpdateRoleUserDTO dto
    ) {
        userService.updateUserRole(userId, dto);
        return ResponseEntity.ok(ApiResponse.success(
                200,
                "Cập nhật role thành công"
        ));
    }

    // ================= OWNER OR ADMIN =================

    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserResponse>> updateProfile(
            @PathVariable Integer userId,
            @RequestBody @Valid UpdateUserDTO dto
    ) {
        User user = userService.updateProfile(userId, dto);
        return ResponseEntity.ok(ApiResponse.success(
                200,
                userMapper.toResponseDTO(user),
                "Cập nhật thông tin user thành công"
        ));
    }

    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @PutMapping("/{userId}/password")
    public ResponseEntity<ApiResponse<String>> changePassword(
            @PathVariable Integer userId,
            @RequestBody @Valid ChangePasswordUserDTO dto
    ) {
        userService.changePassword(userId, dto);
        return ResponseEntity.ok(ApiResponse.success(
                200,
                "Đổi mật khẩu thành công"));
    }
}