package com.example.coursems.dto.enrollment;

import com.example.coursems.entity.enums.StatusEnrollments;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EnrollmentResponse {
    private Integer enrollmentId;
    private String studentName;
    private Integer courseId;
    private LocalDateTime enrollmentDate;
    private StatusEnrollments status;
    private LocalDateTime completionDate;
    private Double progressPercentage;
}
