package com.example.coursems.dto.course;

import com.example.coursems.entity.Lesson;
import com.example.coursems.entity.User;
import com.example.coursems.entity.enums.StatusCourse;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class CourseResponse {
    private Integer courseId;
    private String title;
    private String description;
    private Integer teacherId;
    private String teacherName;
    private Double price;
    private Integer durationHours;
    private StatusCourse status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
