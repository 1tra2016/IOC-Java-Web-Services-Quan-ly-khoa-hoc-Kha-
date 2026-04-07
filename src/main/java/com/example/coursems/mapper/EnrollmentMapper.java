package com.example.coursems.mapper;

import com.example.coursems.dto.enrollment.EnrollmentResponse;
import com.example.coursems.dto.lesson.CreateLessonDTO;
import com.example.coursems.dto.lesson.LessonResponse;
import com.example.coursems.dto.lesson.LessonSummaryResponse;
import com.example.coursems.entity.Enrollment;
import com.example.coursems.entity.Lesson;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EnrollmentMapper {

    @Mapping(target = "courseId", source = "course.courseId", defaultValue = "0")
    @Mapping(target = "studentName", source = "student.fullName",defaultValue = "Not Found")
    EnrollmentResponse toResponse(Enrollment enrollment);
}