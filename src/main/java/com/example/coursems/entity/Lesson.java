package com.example.coursems.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "lessons", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"course_id", "order_index"})
})

public class Lesson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "lesson_id")
    private Integer lessonId;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(length = 500, name = "content_url")
    private String contentUrl;

    @Column(columnDefinition = "TEXT", name = "text_content")
    private String textContent;

    @Column(nullable = false, name = "order_index")
    private Integer orderIndex;

    @Column(nullable = false,name = "is_published")
    private Boolean isPublished = false;

    @Column(nullable = false,name = "create_at")
    private LocalDateTime createdAt;

    @Column(nullable =true, name = "update_at")
    private LocalDateTime updatedAt;
}