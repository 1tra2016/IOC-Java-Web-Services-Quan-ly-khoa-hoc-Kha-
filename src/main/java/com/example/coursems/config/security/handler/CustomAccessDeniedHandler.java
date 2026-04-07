package com.example.coursems.config.security.handler;

import com.example.coursems.dto.response.FieldErrorResponse;
import com.example.coursems.entity.enums.Role;
import com.example.coursems.utils.SecurityUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import com.example.coursems.dto.response.ApiResponse;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

    private final ObjectMapper objectMapper;

    @Override
    public void handle(
            HttpServletRequest request,
            HttpServletResponse response,
            AccessDeniedException accessDeniedException
    ) throws IOException {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("application/json");

        Role role = SecurityUtils.getCurrentUserRole();
        List<FieldErrorResponse> errors = List.of(
                new FieldErrorResponse("Role", role+" không phù hợp để truy cập")
        );

        ApiResponse<Object> apiResponse =
                ApiResponse.error(403, errors, "Bạn bị chặn lại ở Security");

        response.getWriter().write(objectMapper.writeValueAsString(apiResponse));
    }
}