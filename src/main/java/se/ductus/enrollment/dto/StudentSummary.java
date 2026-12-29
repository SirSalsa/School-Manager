package se.ductus.enrollment.dto;

import io.quarkus.hibernate.orm.panache.common.NestedProjectedClass;
import io.quarkus.hibernate.orm.panache.common.ProjectedFieldName;

@NestedProjectedClass
public record StudentSummary(
        @ProjectedFieldName("id")
        Long studentId,
        @ProjectedFieldName("name")
        String studentName
) {}
