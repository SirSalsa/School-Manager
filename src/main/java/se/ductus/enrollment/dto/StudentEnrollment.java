package se.ductus.enrollment.dto;

import io.quarkus.hibernate.orm.panache.common.ProjectedFieldName;
import se.ductus.enrollment.enums.Grade;

public record StudentEnrollment(
        @ProjectedFieldName("id")
        Long enrollmentId,
        @ProjectedFieldName("student.id")
        Long studentId,
        @ProjectedFieldName("student.name")
        String studentName,
        Grade grade,
        @ProjectedFieldName("course")
        CourseSummary courseSummary
) {}
