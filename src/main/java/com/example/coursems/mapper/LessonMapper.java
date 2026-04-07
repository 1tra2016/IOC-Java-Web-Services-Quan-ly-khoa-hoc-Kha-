package com.example.coursems.mapper;

import com.example.coursems.dto.lesson.LessonResponse;
import com.example.coursems.dto.lesson.CreateLessonDTO;
import com.example.coursems.dto.lesson.LessonSummaryResponse;
import com.example.coursems.entity.Lesson;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface LessonMapper {

    @Mapping(target = "course", ignore = true)
    Lesson toEntity(CreateLessonDTO dto);

    @Mapping(target = "courseId", source = "course.courseId", defaultValue = "0")
    @Mapping(target = "courseTitle", source = "course.title",defaultValue = "none")
    LessonResponse toResponse(Lesson course);

    LessonSummaryResponse toResponseSummary(Lesson lesson);
}