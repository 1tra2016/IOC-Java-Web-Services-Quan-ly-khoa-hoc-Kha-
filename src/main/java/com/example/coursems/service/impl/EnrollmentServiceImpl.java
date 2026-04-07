package com.example.coursems.service.impl;

import com.example.coursems.config.security.user.CustomUserDetails;
import com.example.coursems.entity.*;
import com.example.coursems.entity.enums.Role;
import com.example.coursems.entity.enums.StatusEnrollments;
import com.example.coursems.exception.exceptions.BadRequestException;
import com.example.coursems.exception.exceptions.ResourceNotFoundException;
import com.example.coursems.repository.EnrollmentRepository;
import com.example.coursems.repository.LessonProgressRepository;
import com.example.coursems.repository.LessonRepository;
import com.example.coursems.service.ICourseService;
import com.example.coursems.service.IEnrollmentService;
import com.example.coursems.service.IUserService;
import com.example.coursems.utils.SecurityUtils;
import jakarta.persistence.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.security.auth.Subject;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements IEnrollmentService {
    private final IUserService userService;
    private final ICourseService courseService;
    private final EnrollmentRepository enrollmentRepository;
    private final LessonProgressRepository lessonProgressRepository;
    private final LessonRepository lessonRepository;

    @Override
    public Page<Enrollment> getMyEnrollments(Pageable pageable) {
        return enrollmentRepository.findByStudent_UserId(SecurityUtils.getCurrentUserId(), pageable);
    }

    @Override
    public Enrollment enrollCourse(Integer courseId) {
        Integer userId = SecurityUtils.getCurrentUserId();
        if(enrollmentRepository.existsByStudent_UserIdAndCourse_CourseId(userId, courseId)) throw new BadRequestException("Đơn đăng kí đã tồn tại");

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(userService.getUserById(userId));
        enrollment.setCourse(courseService.getCourseById(courseId));
        enrollment.setEnrollmentDate(LocalDateTime.now());
        enrollment.setStatus(StatusEnrollments.ENROLLED);
        enrollment.setProgressPercentage(0.0);
        return enrollmentRepository.save(enrollment);
    }

    @Override
    public Enrollment getMyEnrollmentById(Integer enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy Enrollment có id " + enrollmentId));
        checkOwner(enrollment);
        return enrollment;
    }

    @Override
    @Transactional
    public Enrollment completeLesson(Integer enrollmentId, Integer lessonId) {
        //Lấy enrollment
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy đăng kí có id: "+enrollmentId));
        checkOwner(enrollment);

        //Lấy lesson
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bài học có id: "+lessonId));

        //Validate
        if (!lesson.getCourse().getCourseId().equals(enrollment.getCourse().getCourseId())) {
            throw new BadRequestException("Bài học này không thuộc khóa học đã đăng ký");
        }

        //Tìm hoặc tạo LessonProgress
        LessonProgress progress = lessonProgressRepository
                .findByEnrollmentAndLesson(enrollment, lesson)
                .orElseGet(() -> {
                    LessonProgress lp = new LessonProgress();
                    lp.setEnrollment(enrollment);
                    lp.setLesson(lesson);
                    lp.setIsCompleted(false);
                    lp.setLastAccessedAt(LocalDateTime.now());
                    return lp;
                });

        //Nếu chưa completed thì mới update
        if (!progress.getIsCompleted()) {
            progress.setIsCompleted(true);
            progress.setCompletedAt(LocalDateTime.now());
        }

        progress.setLastAccessedAt(LocalDateTime.now());

        lessonProgressRepository.save(progress);

        //Tính progress %
        long totalLessons = lessonRepository.countByCourseAndIsPublishedTrue(enrollment.getCourse());
        long completedLessons = lessonProgressRepository.countByEnrollmentAndIsCompletedTrue(enrollment);

        double percentage = totalLessons == 0 ? 0 : (completedLessons * 100.0) / totalLessons;

        enrollment.setProgressPercentage(percentage);

        //Nếu hoàn thành hết
        if (percentage == 100.0) {
            enrollment.setStatus(StatusEnrollments.COMPLETED);
            enrollment.setCompletionDate(LocalDateTime.now());
        }

        return enrollmentRepository.save(enrollment);
    }

    private void checkOwner(Enrollment enrollment) {
        Integer studentId = SecurityUtils.getCurrentUserId();
        User user = userService.getUserById(studentId);
        if(enrollment.getStudent() != user) throw new AccessDeniedException("Bạn không phải người đăng ký bài học này");
    }
}
