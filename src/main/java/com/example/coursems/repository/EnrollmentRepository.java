package com.example.coursems.repository;

import com.example.coursems.entity.Enrollment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer> {

    Page<Enrollment> findByStudent_UserId(Integer userId, Pageable pageable);
    boolean existsByStudent_UserIdAndCourse_CourseId(Integer userId, Integer  courseId);
}
