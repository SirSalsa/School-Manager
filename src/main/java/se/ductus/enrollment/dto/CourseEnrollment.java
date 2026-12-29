package se.ductus.enrollment.dto;

import se.ductus.enrollment.enums.Grade;

public record CourseEnrollment(
        Long enrollmentId,
        Long courseId,
        String courseName,
        Grade grade,
        StudentSummary studentSummary
) {}

