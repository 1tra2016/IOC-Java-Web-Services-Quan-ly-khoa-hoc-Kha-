package com.example.coursems.controller;


import com.example.coursems.dto.enrollment.EnrollmentResponse;
import com.example.coursems.dto.response.ApiResponse;
import com.example.coursems.dto.response.PageResponse;
import com.example.coursems.dto.user.UserResponse;
import com.example.coursems.entity.Enrollment;
import com.example.coursems.mapper.EnrollmentMapper;
import com.example.coursems.mapper.ResponseMapper;
import com.example.coursems.service.ICourseService;
import com.example.coursems.service.IEnrollmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {
    private final IEnrollmentService enrollmentService;
    private final EnrollmentMapper enrollmentMapper;
    private final ResponseMapper responseMapper;

    @GetMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ApiResponse<PageResponse<EnrollmentResponse>>> getMyEnrollment(
            @PageableDefault(size = 10, sort = "enrollmentId")
            Pageable pageable
    ) {
        Page<Enrollment> page = enrollmentService.getMyEnrollments(pageable);
        PageResponse<EnrollmentResponse> pageResponse = responseMapper.buildPageResponse(page,enrollmentMapper::toResponse);
        return ResponseEntity.ok(ApiResponse.success(
                200,
                pageResponse,
                "Lấy danh sách đăng ký thành công"
        ));
    }

    @GetMapping("/{enrollmentId}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ApiResponse<EnrollmentResponse>> getMyEnrollment(@PathVariable Integer enrollmentId) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                enrollmentMapper.toResponse(enrollmentService.getMyEnrollmentById(enrollmentId)),
                "Lấy chi tiết đăng ký thành công"
        ));
    }


    @PostMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ApiResponse<EnrollmentResponse>> createEnrollment(@RequestParam Integer enrollmentId) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                enrollmentMapper.toResponse(enrollmentService.enrollCourse(enrollmentId)),
                "Đăng ký bài học thành công"
        ));
    }

    @PutMapping("/{enrollmentId}/complete-lesson/{lessonId}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ApiResponse<EnrollmentResponse>> completeEnrollment(
            @PathVariable Integer enrollmentId,
            @PathVariable Integer lessonId
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                enrollmentMapper.toResponse(enrollmentService.completeLesson(enrollmentId, lessonId)),
                "Cập nhật trạng thái bài học thành công"
        ));
    }
}
