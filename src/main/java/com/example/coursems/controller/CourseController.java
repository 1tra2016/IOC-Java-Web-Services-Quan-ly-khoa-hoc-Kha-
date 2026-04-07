package com.example.coursems.controller;

import com.example.coursems.dto.course.CourseInforDTO;
import com.example.coursems.dto.course.CourseLessonResponse;
import com.example.coursems.dto.course.CourseResponse;
import com.example.coursems.dto.course.UpdateCourseStatusDTO;
import com.example.coursems.dto.lesson.CreateLessonDTO;
import com.example.coursems.dto.lesson.LessonResponse;
import com.example.coursems.dto.response.ApiResponse;
import com.example.coursems.dto.response.PageResponse;
import com.example.coursems.entity.Course;
import com.example.coursems.entity.enums.StatusCourse;
import com.example.coursems.mapper.CourseMapper;
import com.example.coursems.mapper.LessonMapper;
import com.example.coursems.mapper.ResponseMapper;
import com.example.coursems.service.ICourseService;
import com.example.coursems.service.ILessonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {
    private final ResponseMapper responseMapper;

    private final ICourseService courseService;
    private final CourseMapper courseMapper;

    private final ILessonService lessonService;
    private final LessonMapper lessonMapper;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<CourseResponse>>> getAllCourses(
            @RequestParam(required = false) StatusCourse status,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer teacherId,
            @PageableDefault(size = 10, sort = "id")
            Pageable pageable
    ) {
        Page<Course> page = courseService.getAllCourses(status, keyword, teacherId, pageable);
        PageResponse<CourseResponse> pageResponse = responseMapper.buildPageResponse(page, courseMapper::toResponse);
        return ResponseEntity.ok(ApiResponse.success(
                200,
                pageResponse,
                "Lấy danh sách khóa học thành công"
        ));
    }

    @GetMapping("/{courseId}")
    public ResponseEntity<ApiResponse<CourseLessonResponse>> getCourseDetails(@PathVariable Integer courseId) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                courseService.getCourseDetails(courseId),
                "Lấy Chi tiết khóa học thành công"
        ));
    }

    @GetMapping("/{courseId}/lessons")
    public ResponseEntity<ApiResponse<List<LessonResponse>>> getLessonsByCourse(@PathVariable Integer courseId) {
        List<LessonResponse> response = lessonService.getLessonsByCourse(courseId)
                .stream().map(lessonMapper::toResponse)
                .toList();
        return ResponseEntity.ok(ApiResponse.success(
                200,
                response,
                "Lấy danh sách bài học của khóa học thành công"
        ));
    }

    @PostMapping("")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CourseResponse>> createCourse(
            @RequestBody @Valid CourseInforDTO dto
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                201,
                courseMapper.toResponse(courseService.createCourse(dto)),
                "Tạo khóa học thành công"
        ));
    }

    @PutMapping("/{courseId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CourseResponse>> updateCourse(
            @PathVariable Integer courseId,
            @RequestBody @Valid CourseInforDTO dto
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                 courseMapper.toResponse(courseService.updateCourse(courseId, dto)),
                "Cập nhật khóa học thành công"
        ));
    }

    @DeleteMapping("/{courseId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CourseResponse>> deleteCourse(@PathVariable Integer courseId) {
        courseService.deleteCourse(courseId);
        return ResponseEntity.ok(ApiResponse.success(
                200,
                "Xóa khóa học thành công"
        ));
    }

    @PutMapping("/{courseId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CourseResponse>> updateCourseStatus(
            @PathVariable Integer courseId,
            @RequestBody UpdateCourseStatusDTO dto
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                courseMapper.toResponse(courseService.updateCourseStatus(courseId, dto.getStatus())),
                "Cập nhật trạng thái khóa học thành công"
        ));
    }

    @PostMapping("/{courseId}/lessons")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public ResponseEntity<ApiResponse<CourseLessonResponse>> createLesson(
            @PathVariable Integer courseId,
            @RequestBody @Valid CreateLessonDTO dto
    ) {
        lessonService.createLesson(courseId, dto);
        CourseLessonResponse response = courseService.getCourseDetails(courseId);
        return ResponseEntity.ok(ApiResponse.success(
                200,
                response,
                "Tạo bài học cho khóa học thành công"
        ));
    }
}
