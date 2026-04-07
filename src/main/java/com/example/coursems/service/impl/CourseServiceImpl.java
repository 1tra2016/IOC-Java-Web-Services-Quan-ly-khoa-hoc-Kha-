package com.example.coursems.service.impl;

import com.example.coursems.dto.course.CourseLessonResponse;
import com.example.coursems.dto.course.CourseInforDTO;
import com.example.coursems.dto.lesson.LessonSummaryResponse;
import com.example.coursems.entity.Course;
import com.example.coursems.entity.User;
import com.example.coursems.entity.enums.Role;
import com.example.coursems.entity.enums.StatusCourse;
import com.example.coursems.exception.exceptions.BadRequestException;
import com.example.coursems.exception.exceptions.ResourceNotFoundException;
import com.example.coursems.mapper.CourseMapper;
import com.example.coursems.mapper.LessonMapper;
import com.example.coursems.repository.CourseRepository;
import com.example.coursems.service.ICourseService;
import com.example.coursems.service.ILessonService;
import com.example.coursems.service.IUserService;
import com.example.coursems.utils.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements ICourseService {

    private final CourseRepository courseRepository;
    private final IUserService userService;
    private final CourseMapper courseMapper;
    private final ILessonService lessonService;
    private final LessonMapper lessonMapper;

    @Override
    public Page<Course> getAllCourses(StatusCourse status, String keyword, Integer teacherId, Pageable pageable) {
        // kiểm tra role
        Role role = SecurityUtils.getCurrentUserRole();
        if (role == Role.ROLE_STUDENT || role == Role.ROLE_TEACHER) {
            status = StatusCourse.PUBLISHED;
        }
        return courseRepository.searchCourses(status, keyword, teacherId, pageable);
    }

    @Override
    public Course getCourseById(Integer courseId) {
        Course course = courseRepository.findByCourseId(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Khóa học không tồn tại"));

        Role role = SecurityUtils.getCurrentUserRole();
        if (role != Role.ROLE_ADMIN && course.getStatus() != StatusCourse.PUBLISHED) {
            throw new BadRequestException("Khóa học này không public");
        }

        return course;
    }


    // các chức năng dành riêng admin

    @Override
    public Course createCourse(CourseInforDTO request) {
        Course course = courseMapper.toEntity(request);

        User teacher = userService.getTeacherById(request.getTeacherId());
        course.setTeacher(teacher);

        course.setStatus(StatusCourse.DRAFT);
        course.setCreatedAt(LocalDateTime.now());

        return courseRepository.save(course);
    }

    @Override
    public Course updateCourse(Integer courseId, CourseInforDTO request) {
        Course course = getCourseById(courseId);

        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setPrice(request.getPrice());
        course.setDurationHours(request.getDurationHours());

        course.setUpdatedAt(LocalDateTime.now());

        User teacher = userService.getTeacherById(request.getTeacherId());
        course.setTeacher(teacher);

        return courseRepository.save(course);
    }

    @Override
    public void deleteCourse(Integer courseId) {
        Course course = getCourseById(courseId);
        courseRepository.delete(course);
    }

    @Override
    public Course updateCourseStatus(Integer courseId, StatusCourse status) {
        Course course = getCourseById(courseId);
        course.setStatus(status);
        course.setUpdatedAt(LocalDateTime.now());
        return courseRepository.save(course);
    }

    @Override
    public CourseLessonResponse getCourseDetails(Integer courseId){
        Course course = getCourseById(courseId);
        List<LessonSummaryResponse> listLesson = lessonService.getLessonsByCourse(courseId)
                .stream().map(lessonMapper::toResponseSummary)
                .toList();

        return  CourseLessonResponse.builder()
                .courseSummaryResponse(courseMapper.toSummary(course))
                .lessonResponseList(listLesson)
                .build();
    }
}
