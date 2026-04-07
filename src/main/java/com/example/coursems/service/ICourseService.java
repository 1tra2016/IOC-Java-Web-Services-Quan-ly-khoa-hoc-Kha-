package com.example.coursems.service;

import com.example.coursems.dto.course.CourseLessonResponse;
import com.example.coursems.dto.course.CourseInforDTO;
import com.example.coursems.entity.Course;
import com.example.coursems.entity.enums.StatusCourse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ICourseService {

    Page<Course> getAllCourses(StatusCourse status, String keyword, Integer teacherId,  Pageable pageable);
    Course getCourseById(Integer courseId);

    // admin
    Course createCourse(CourseInforDTO request);
    Course updateCourse(Integer courseId, CourseInforDTO request);
    void deleteCourse(Integer courseId);
    Course updateCourseStatus(Integer courseId, StatusCourse status);

    // get Course with lesson
    CourseLessonResponse getCourseDetails(Integer courseId);
}
