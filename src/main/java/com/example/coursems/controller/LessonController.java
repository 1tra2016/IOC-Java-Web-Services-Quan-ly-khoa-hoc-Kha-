package com.example.coursems.controller;

import com.example.coursems.dto.lesson.CreateLessonDTO;
import com.example.coursems.dto.lesson.LessonResponse;
import com.example.coursems.dto.lesson.UpdateLessonDTO;
import com.example.coursems.dto.lesson.UpdateLessonStatusDTO;
import com.example.coursems.dto.response.ApiResponse;
import com.example.coursems.mapper.LessonMapper;
import com.example.coursems.service.ILessonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
public class LessonController {
    private final ILessonService lessonService;
    private final LessonMapper  lessonMapper;


    @GetMapping("/{lessonId}")
    public ResponseEntity<ApiResponse<LessonResponse>> getLessonDetails(@PathVariable Integer lessonId) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                lessonMapper.toResponse(lessonService.getPublishedLessonById(lessonId)),
                "Lấy Chi tiết bài học thành công"
        ));
    }

    @PutMapping("/{lessonId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public ResponseEntity<ApiResponse<LessonResponse>> updateLesson(
            @PathVariable Integer lessonId,
            @RequestBody @Valid UpdateLessonDTO dto
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                lessonMapper.toResponse(lessonService.updateLesson(lessonId, dto)),
                "Cập nhật bài học thành công"
        ));
    }

    @DeleteMapping("/{lessonId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public ResponseEntity<ApiResponse<LessonResponse>> deleteLesson(@PathVariable Integer lessonId) {
        lessonService.deleteLesson(lessonId);
        return ResponseEntity.ok(ApiResponse.success(
                200,
                "Xóa bài học thành công"
        ));
    }

    @PutMapping("/{lessonId}/public")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public ResponseEntity<ApiResponse<LessonResponse>> updateLessonStatus(
            @PathVariable Integer lessonId,
            @RequestBody UpdateLessonStatusDTO dto
    ) {

        return ResponseEntity.ok(ApiResponse.success(
                200,
                lessonMapper.toResponse(lessonService.updatePublishStatus(lessonId, dto.getIsPublic())),
                "Cập nhật trạng thái bài học thành công"
        ));
    }
}
