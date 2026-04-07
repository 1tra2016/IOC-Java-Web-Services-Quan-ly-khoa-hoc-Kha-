package com.example.coursems.dto.lesson;

import com.example.coursems.entity.Course;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LessonResponse {
    private Integer lessonId;
    private Integer courseId;
    private String CourseTitle;
    private String title;
    private String contentUrl;
    private String textContent;
    private Integer orderIndex;
    private Boolean isPublished;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
