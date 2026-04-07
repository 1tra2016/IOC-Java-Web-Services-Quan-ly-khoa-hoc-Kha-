package com.example.coursems.service.impl;

import com.example.coursems.config.security.user.CustomUserDetails;
import com.example.coursems.dto.lesson.UpdateLessonDTO;
import com.example.coursems.entity.enums.Role;
import com.example.coursems.exception.exceptions.BadRequestException;
import com.example.coursems.mapper.LessonMapper;
import com.example.coursems.repository.CourseRepository;
import com.example.coursems.service.ILessonService;

import com.example.coursems.dto.lesson.CreateLessonDTO;
import com.example.coursems.entity.Course;
import com.example.coursems.entity.Lesson;
import com.example.coursems.exception.exceptions.ResourceNotFoundException;
import com.example.coursems.repository.LessonRepository;
import com.example.coursems.utils.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements ILessonService {

    private final LessonRepository lessonRepository;
    private final CourseRepository courseRepository;
    private final LessonMapper lessonMapper;

    @Override
    public List<Lesson> getLessonsByCourse(Integer courseId) {
        if (SecurityUtils.getCurrentUserRole() == Role.ROLE_ADMIN) {
            return lessonRepository.findByCourse_CourseId(courseId);
        }
        return lessonRepository.findByCourse_CourseIdAndIsPublished(courseId, true);
    }

    @Override
    public Lesson getLessonById(Integer lessonId) {
        return lessonRepository.findByLessonId(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bài học với id = " + lessonId));
    }

    @Override
    public Lesson getPublishedLessonById(Integer lessonId) {
        Lesson lesson = getLessonById(lessonId);
        if(lesson.getIsPublished()) throw new ResourceNotFoundException("Bài học này hiện chưa public");
        return lesson;
    }

    @Override
    public Lesson createLesson(Integer courseId, CreateLessonDTO request) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Khóa học không tồn tại"));

        //check role bằng course
        CustomUserDetails currentUser = SecurityUtils.getCurrentUser();
        if (currentUser.getRole() == Role.ROLE_TEACHER &&
                !currentUser.getId().equals(course.getTeacher().getUserId())) {
            throw new AccessDeniedException("Bạn không phải giáo viên phụ trách của môn học này");
        }

        // Check trùng
        boolean exists = lessonRepository.existsByCourse_CourseIdAndOrderIndex(courseId, request.getOrderIndex());
        if (exists) throw new BadRequestException("orderIndex đã tồn tại trong khóa học này");

        Lesson lesson = lessonMapper.toEntity(request);
        lesson.setCourse(course);
        lesson.setIsPublished(true);
        lesson.setCreatedAt(LocalDateTime.now());

        return lessonRepository.save(lesson);
    }

    @Override
    public Lesson updateLesson(Integer lessonId, UpdateLessonDTO request) {
        checkRole(lessonId);

        Lesson lesson = getLessonById(lessonId);
        lesson.setTitle(request.getTitle());
        lesson.setContentUrl(request.getContentUrl());
        lesson.setTextContent(request.getTextContent());
        lesson.setOrderIndex(lesson.getOrderIndex());

        lesson.setUpdatedAt(LocalDateTime.now());

        return lessonRepository.save(lesson);
    }

    @Override
    public void deleteLesson(Integer lessonId) {
        checkRole(lessonId);

        Lesson lesson = getLessonById(lessonId);
        lessonRepository.delete(lesson);
    }

    @Override
    public Lesson updatePublishStatus(Integer lessonId, Boolean isPublished) {
        checkRole(lessonId);

        Lesson lesson = getLessonById(lessonId);
        lesson.setIsPublished(isPublished);
        lesson.setUpdatedAt(LocalDateTime.now());
        return lessonRepository.save(lesson);
    }

    //check role bằng lesson
    private void checkRole(Integer lessonId) {
        CustomUserDetails user = SecurityUtils.getCurrentUser();
        if (user.getRole() == Role.ROLE_TEACHER &&
                !lessonRepository.existsByLessonIdAndCourseTeacherId(lessonId, user.getId())) {
            throw new AccessDeniedException("Bạn không phải giáo viên phụ trách của môn học này");
        }
        //admin và teacher thì cho phép
        //student được chặn từ controller, students chỉ được truy cập các phương thức get
    }

}
