package se.ductus.enrollment.dto;

import se.ductus.enrollment.enums.Grade;

public record EnrollmentUpdateRequest(
        Long id,
        Grade grade
) {}
