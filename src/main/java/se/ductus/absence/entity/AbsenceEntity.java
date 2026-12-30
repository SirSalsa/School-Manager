package se.ductus.absence.entity;

import jakarta.persistence.*;
import se.ductus.absence.dto.Absence;
import se.ductus.absence.enums.AbsenceType;
import se.ductus.student.entity.StudentEntity;

import java.time.Duration;
import java.time.LocalDate;

@Entity
@Table(name="absences")
public class AbsenceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private StudentEntity student;

    @Column(nullable = false)
    private String reporter;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private Duration duration;

    @Enumerated(EnumType.STRING)
    @Column(name = "absence_type", nullable = false)
    private AbsenceType absenceType;

    public Absence toDto() {
        return new Absence(id, student.id, reporter, date, duration, absenceType);
    }
}
