package com.example.coursems.dto.lesson;

import lombok.Data;

@Data
public class LessonSummaryResponse {
    private Integer lessonId;
    private String title;
    private String contentUrl;
    private String textContent;
    private Integer orderIndex;
}
