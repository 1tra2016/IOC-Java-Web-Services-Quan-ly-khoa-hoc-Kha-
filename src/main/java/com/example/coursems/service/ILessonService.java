package com.example.coursems.service;

import com.example.coursems.dto.lesson.CreateLessonDTO;
import com.example.coursems.dto.lesson.UpdateLessonDTO;
import com.example.coursems.entity.Lesson;

import java.util.List;

public interface ILessonService {
    List<Lesson> getLessonsByCourse(Integer courseId);

    Lesson getLessonById(Integer lessonId);
    Lesson getPublishedLessonById(Integer lessonId);
    Lesson createLesson(Integer courseId, CreateLessonDTO request);
    Lesson updateLesson(Integer lessonId, UpdateLessonDTO request);
    void deleteLesson(Integer lessonId);
    Lesson updatePublishStatus(Integer lessonId, Boolean isPublished);
}