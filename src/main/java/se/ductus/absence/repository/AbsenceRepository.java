package se.ductus.absence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import se.ductus.absence.entity.AbsenceEntity;

import java.util.List;

@ApplicationScoped
public class AbsenceRepository implements PanacheRepository<AbsenceEntity> {

    public List<AbsenceEntity> findByStudentId(Long studentId) {
        return list("student.id", studentId);
    }
}
