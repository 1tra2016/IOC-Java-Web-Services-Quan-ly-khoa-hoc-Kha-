package com.example.coursems.repository;

import com.example.coursems.entity.Course;
import com.example.coursems.entity.Lesson;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Integer> {
    List<Lesson> findByCourse_CourseIdAndIsPublished(Integer courseId, Boolean isPublished);
    List<Lesson> findByCourse_CourseId(Integer courseId);

    Optional<Lesson> findByLessonId(Integer lessonId);
    boolean existsByCourse_CourseIdAndOrderIndex(Integer courseId, Integer orderIndex);

    @Query("""
    SELECT CASE WHEN COUNT(l) > 0 THEN true ELSE false END
    FROM Lesson l
    WHERE l.lessonId = :lessonId
    AND l.course.teacher.userId = :userId
""")

    boolean existsByLessonIdAndCourseTeacherId(Integer lessonId, Integer userId);
    Integer countByCourseAndIsPublishedTrue(Course course);
}
