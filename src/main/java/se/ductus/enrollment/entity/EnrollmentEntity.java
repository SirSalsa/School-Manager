package se.ductus.enrollment.entity;

import jakarta.persistence.*;
import se.ductus.course.entity.CourseEntity;
import se.ductus.enrollment.dto.Enrollment;
import se.ductus.enrollment.enums.Grade;
import se.ductus.student.entity.StudentEntity;

@Entity
@Table(name = "enrollments")
public class EnrollmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private StudentEntity student;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private CourseEntity course;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Grade grade = Grade.NONE;

    public EnrollmentEntity(StudentEntity student, CourseEntity course, Grade grade) {
        this.student = student;
        this.course = course;
        this.grade = grade;
    }

    public Enrollment toDto(){
        return new Enrollment(id, student.id, course.id, grade);
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}
