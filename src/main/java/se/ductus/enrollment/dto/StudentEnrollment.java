package se.ductus.enrollment.dto;

import se.ductus.enrollment.enums.Grade;

public record StudentEnrollment(
        Long enrollmentId,
        Long studentId,
        String studentName,
        Grade grade,
        CourseSummary courseSummary
) {}
