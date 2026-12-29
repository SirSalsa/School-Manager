package se.ductus.enrollment.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.quarkus.hibernate.orm.panache.common.NestedProjectedClass;

@NestedProjectedClass
public record StudentSummary(
        @JsonProperty("studentId") Long id,
        @JsonProperty("studentName") String name
) {}
