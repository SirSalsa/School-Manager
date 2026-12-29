package se.ductus.enrollment.dto;

import io.quarkus.hibernate.orm.panache.common.NestedProjectedClass;
import io.quarkus.hibernate.orm.panache.common.ProjectedFieldName;

@NestedProjectedClass
public record CourseSummary(
        @ProjectedFieldName("id")
        Long courseId,
        @ProjectedFieldName("name")
        String courseName
) {}
