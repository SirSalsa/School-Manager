package se.ductus.absence.dto;

import se.ductus.absence.enums.AbsenceType;

import java.time.Duration;
import java.time.LocalDate;

public record Absence(
        Long id,
        Long studentId,
        String reporter,
        LocalDate date,
        Duration duration,
        AbsenceType absenceType
) {}
