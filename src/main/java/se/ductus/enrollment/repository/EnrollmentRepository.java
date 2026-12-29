package se.ductus.enrollment.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import se.ductus.course.entity.CourseEntity;
import se.ductus.enrollment.dto.*;
import se.ductus.enrollment.entity.EnrollmentEntity;
import se.ductus.student.entity.StudentEntity;

import java.util.List;

@ApplicationScoped
public class EnrollmentRepository implements PanacheRepository<EnrollmentEntity> {

    public List<StudentEnrollment> findByStudentId(Long studentId) {
        return find("student.id", studentId)
                .project(StudentEnrollment.class)
                .list();
    }

    public List<CourseEnrollment> findByCourseId(Long courseId) {
        return find("course.id", courseId)
                .project(CourseEnrollment.class)
                .list();
    }

    public Enrollment createEnrollment(EnrollmentCreateRequest request) {
        var student = getEntityManager()
                .getReference(StudentEntity.class, request.studentId());

        var course = getEntityManager()
                .getReference(CourseEntity.class, request.courseId());

        var enrollment = new EnrollmentEntity(student, course, request.grade());

        persist(enrollment);

        return enrollment.toDto();
    }
}
