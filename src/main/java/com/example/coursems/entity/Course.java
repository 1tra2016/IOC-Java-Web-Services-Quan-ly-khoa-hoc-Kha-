package com.example.coursems.entity;

import com.example.coursems.entity.enums.StatusCourse;
import jakarta.persistence.Entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private Integer courseId;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne
    @JoinColumn(name = "teacher_id", nullable = false)
    private User teacher;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false, name = "duration_hours")
    private Integer durationHours;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusCourse status;

    @Column(nullable = false,name = "create_at")
    private LocalDateTime createdAt;

    @Column(nullable = true, name = "update_at")
    private LocalDateTime updatedAt;

}