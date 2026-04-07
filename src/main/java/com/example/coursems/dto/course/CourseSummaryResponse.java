package com.example.coursems.dto.course;

import lombok.Data;

@Data
public class CourseSummaryResponse {
    private Integer courseId;
    private String title;
    private String description;
    private String teacherName;
    private Double price;
    private Integer durationHours;
}
