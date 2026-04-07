package com.example.coursems.repository;

import com.example.coursems.entity.Course;
import com.example.coursems.entity.Lesson;
import com.example.coursems.entity.enums.StatusCourse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {
    @Query("""
    SELECT c FROM Course c
    WHERE (:status IS NULL OR c.status = :status)
      AND (:teacherId IS NULL OR c.teacher.userId = :teacherId)
      AND (:keyword IS NULL OR 
           LOWER(c.title) LIKE LOWER(CONCAT('%', CAST(:keyword AS string), '%')) OR
           LOWER(c.description) LIKE LOWER(CONCAT('%', CAST(:keyword AS string), '%')))
""")
    Page<Course> searchCourses(
            @Param("status") StatusCourse status,
            @Param("keyword") String keyword,
            @Param("teacherId") Integer teacherId,
            Pageable pageable
    );

    Optional<Course> findByCourseId(Integer courseId);
}
