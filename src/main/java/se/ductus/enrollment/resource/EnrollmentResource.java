package se.ductus.enrollment.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.Operation;
import se.ductus.enrollment.dto.*;
import se.ductus.enrollment.service.EnrollmentService;

import java.util.List;

@Path("/enrollments")
public class EnrollmentResource {

    private final EnrollmentService enrollmentService;

    @Inject
    public EnrollmentResource(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "List all enrollments.")
    public List<Enrollment> getEnrollments() {
        return enrollmentService.getEnrollments();
    }

    @GET
    @Path("/student/{studentId}")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "List enrollments for a student.")
    public List<StudentEnrollment> getStudentEnrollments(@PathParam("studentId") Long studentId) {
        return enrollmentService.getStudentEnrollments(studentId);
    }

    @GET
    @Path("/course/{courseId}")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "List enrollments for a course.")
    public List<CourseEnrollment> getCourseEnrollments(@PathParam("courseId") Long courseId) {
        return enrollmentService.getCourseEnrollments(courseId);
    }

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(summary = "Enroll a student in a course.")
    public Enrollment createEnrollment(EnrollmentCreateRequest request) {
        return enrollmentService.enrollStudent(request);
    }

    @PATCH
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Update a student's grade in an enrolled course.")
    public Enrollment updateEnrollment(EnrollmentUpdateRequest request) {
        return enrollmentService.updateEnrollment(request);
    }

    @DELETE
    @Path("/{enrollmentId}")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Remove a student's enrollment from a course.")
    public boolean removeStudent(@PathParam("enrollmentId") Long enrollmentId) {
        return enrollmentService.removeEnrollment(enrollmentId);
    }
}
