package com.example.coursems.utils;

import com.example.coursems.config.security.user.CustomUserDetails;
import com.example.coursems.entity.enums.Role;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtils {

    public static CustomUserDetails getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof CustomUserDetails userDetails)) {
            throw new RuntimeException("Không thể lấy thông tin người dùng hiện tại");
        }
        return userDetails;
    }

    public static Integer getCurrentUserId() {
        return getCurrentUser().getId();
    }

    public static Role getCurrentUserRole() {
        return getCurrentUser().getRole();
    }

}
