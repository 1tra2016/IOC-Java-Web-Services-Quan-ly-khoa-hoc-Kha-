package com.example.coursems.mapper;

import com.example.coursems.dto.course.CourseInforDTO;
import com.example.coursems.dto.course.CourseResponse;
import com.example.coursems.dto.course.CourseSummaryResponse;
import com.example.coursems.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    @Mapping(target = "teacher", ignore = true)
    Course toEntity(CourseInforDTO dto);

    @Mapping(target = "teacherId", source = "teacher.userId")
    @Mapping(target = "teacherName", source = "teacher.fullName")
    CourseResponse toResponse(Course course);

    @Mapping(target = "teacherName", source = "teacher.fullName")
    CourseSummaryResponse toSummary(Course course);
}