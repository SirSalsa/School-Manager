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

    public List<Enrollment> getEnrollments() {
        return enrollmentRepository.listAll()
                .stream()
                .map(EnrollmentEntity::toDto)
                .toList();
    }

    public List<StudentEnrollment> getStudentEnrollments(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    public List<CourseEnrollment> getCourseEnrollments(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }

    @Transactional
    public Enrollment enrollStudent(EnrollmentCreateRequest request) {
        return enrollmentRepository.createEnrollment(request);
    }

    // TODO: Add enrollment search filters for grade and passing status.
    // TODO: Update a student's grade for a course.
    // TODO: Remove a student from a course.
}
