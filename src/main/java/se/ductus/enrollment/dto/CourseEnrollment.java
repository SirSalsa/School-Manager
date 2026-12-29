package se.ductus.enrollment.dto;

import io.quarkus.hibernate.orm.panache.common.ProjectedFieldName;
import se.ductus.enrollment.enums.Grade;

public record CourseEnrollment(
        @ProjectedFieldName("id")
        Long enrollmentId,
        @ProjectedFieldName("course.id")
        Long courseId,
        @ProjectedFieldName("course.name")
        String courseName,
        Grade grade,
        @ProjectedFieldName("student")
        StudentSummary studentSummary
) {}

