package se.ductus.enrollment.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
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

    @Transactional
    public Enrollment updateEnrollment(EnrollmentUpdateRequest request) {
        EnrollmentEntity entity = enrollmentRepository.findById(request.id());

        if (entity == null) {
            throw new NotFoundException("Enrollment not found");
        }

        entity.setGrade(request.grade());

        return entity.toDto();
    }

    @Transactional
    public boolean removeEnrollment(Long enrollmentId) {
        return enrollmentRepository.deleteById(enrollmentId);
    }
}
