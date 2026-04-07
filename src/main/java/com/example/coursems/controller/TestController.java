package com.example.coursems.controller;

import com.example.coursems.dto.response.ApiResponse;
import com.example.coursems.utils.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
public class TestController {
    @GetMapping("/admin-only")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> testAdminOnly() {
        return ResponseEntity.ok(ApiResponse.success(200,
                "testAdminOnly truy cập thành công"
        ));
    }

    @GetMapping("/student-only")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ApiResponse<String>> testStudentOnly() {
        return ResponseEntity.ok(ApiResponse.success(200,
                "testStudentOnly truy cập thành công"
        ));
    }

    @GetMapping("/teacher-only")
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<ApiResponse<String>> testTeacherOnly() {
        return ResponseEntity.ok(ApiResponse.success(200,
                "testTeacherOnly truy cập thành công"
        ));
    }

    @GetMapping("/owner-only/{id}")
    @PreAuthorize("#id == authentication.principal.id")
    public ResponseEntity<ApiResponse<String>> testOwnerOnly(@PathVariable Integer id) {
        System.out.println("Id muốn tryu cập: "+id);
        System.out.println("Id người truy câpj: "+ SecurityUtils.getCurrentUserId());
        return ResponseEntity.ok(ApiResponse.success(200,
                "testOwnerOnly truy cập thành công với id: "+id
        ));
    }

    @GetMapping("/owner-or-admin-only/{id}")
    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    public ResponseEntity<ApiResponse<String>> testOwnerAndAdminOnly(@PathVariable Integer id) {
        System.out.println("Id muốn tryu cập: "+id);
        System.out.println("Id người truy câpj: "+ SecurityUtils.getCurrentUserId());
        return ResponseEntity.ok(ApiResponse.success(200,
                "testOwnerAndAdminOnly truy cập thành công id: "+id
        ));
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse<String>> testLoginOnly() {
        return ResponseEntity.ok(ApiResponse.success(200,
                "Bạn đã đăng nhập"
        ));
    }
}
