package com.example.coursems.repository;

import com.example.coursems.entity.Enrollment;
import com.example.coursems.entity.Lesson;
import com.example.coursems.entity.LessonProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LessonProgressRepository extends JpaRepository<LessonProgress, Integer> {
    Optional<LessonProgress> findByEnrollmentAndLesson(Enrollment enrollment, Lesson lesson);

    Integer countByEnrollmentAndIsCompletedTrue(Enrollment enrollment);
}
