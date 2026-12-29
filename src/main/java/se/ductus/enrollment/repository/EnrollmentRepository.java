package se.ductus.enrollment.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import se.ductus.enrollment.dto.CourseEnrollment;
import se.ductus.enrollment.dto.StudentEnrollment;
import se.ductus.enrollment.entity.EnrollmentEntity;

import java.util.List;

@ApplicationScoped
public class EnrollmentRepository implements PanacheRepository<EnrollmentEntity> {

    public List<StudentEnrollment> findByStudentId(Long studentId) {
        return getEntityManager().createQuery("""
                select new se.ductus.enrollment.dto.StudentEnrollment(
                    e.id,
                    s.id,
                    s.name,
                    e.grade,
                    new se.ductus.enrollment.dto.CourseSummary(c.id, c.name)
                )
                from EnrollmentEntity e
                join e.student s
                join e.course c
                where s.id = :studentId
                """, StudentEnrollment.class)
                .setParameter("studentId", studentId)
                .getResultList();
    }

    public List<CourseEnrollment> findByCourseId(Long courseId) {
        return getEntityManager().createQuery("""
            select new se.ductus.enrollment.dto.CourseEnrollment(
                e.id,
                c.id,
                c.name,
                e.grade,
                new se.ductus.enrollment.dto.StudentSummary(s.id, s.name)
            )
            from EnrollmentEntity e
            join e.course c
            join e.student s
            where c.id = :courseId
            """, CourseEnrollment.class)
                .setParameter("courseId", courseId)
                .getResultList();
    }
}
