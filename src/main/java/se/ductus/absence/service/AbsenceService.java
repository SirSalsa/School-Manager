package se.ductus.absence.service;

import jakarta.enterprise.context.ApplicationScoped;
import se.ductus.absence.dto.Absence;
import se.ductus.absence.entity.AbsenceEntity;
import se.ductus.absence.repository.AbsenceRepository;

import java.util.List;

@ApplicationScoped
public class AbsenceService {

    private final AbsenceRepository absenceRepository;
    public AbsenceService(AbsenceRepository absenceRepository) {
        this.absenceRepository = absenceRepository;
    }

    public List<Absence> getAbsences() {
        return absenceRepository.listAll()
                .stream()
                .map(AbsenceEntity::toDto)
                .toList();
    }

    public List<Absence> getStudentAbsences(Long studentId) {
        return absenceRepository.findByStudentId(studentId)
                .stream()
                .map(AbsenceEntity::toDto)
                .toList();
    }

    // TODO: Report a new absence
}
