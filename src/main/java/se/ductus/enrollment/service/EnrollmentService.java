package se.ductus.enrollment.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import se.ductus.enrollment.dto.*;
import se.ductus.enrollment.entity.EnrollmentEntity;
import se.ductus.enrollment.repository.EnrollmentRepository;

import java.util.List;

@ApplicationScoped
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    // Get all enrollments
    public List<Enrollment> getEnrollments() {
        return enrollmentRepository.listAll()
                .stream()
                .map(EnrollmentEntity::toDto)
                .toList();
    }

    // Search all enrollments with optional filters; grade, passing etc.

    // Get all enrolled courses for a specific student
    public List<StudentEnrollment> getStudentEnrollments(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    // Get all students enrolled for a course
    public List<CourseEnrollment> getCourseEnrollments(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }

    // Register a student on a course
    @Transactional
    public Enrollment enrollStudent(EnrollmentCreateRequest request) {
        return enrollmentRepository.createEnrollment(request);
    }

    // Update a students grade on a course

    // Remove a student from a course
}
