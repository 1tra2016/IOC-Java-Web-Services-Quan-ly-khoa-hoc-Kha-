package com.example.coursems.service;

import com.example.coursems.entity.Enrollment;
import com.example.coursems.entity.LessonProgress;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IEnrollmentService {
    Page<Enrollment> getMyEnrollments(Pageable pageable);
    Enrollment enrollCourse(Integer courseId);
    Enrollment getMyEnrollmentById(Integer enrollmentId);
    Enrollment completeLesson(Integer enrollmentId, Integer lessonId);
}
