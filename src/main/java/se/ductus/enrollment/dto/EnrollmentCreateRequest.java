package se.ductus.enrollment.dto;

import se.ductus.enrollment.enums.Grade;

public record EnrollmentCreateRequest(
        Long studentId,
        Long courseId,
        Grade grade
) {}
