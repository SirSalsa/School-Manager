package se.ductus.enrollment.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.quarkus.hibernate.orm.panache.common.NestedProjectedClass;

@NestedProjectedClass
public record CourseSummary(
        @JsonProperty("courseId") Long id,
        @JsonProperty("courseName") String name
) {}
