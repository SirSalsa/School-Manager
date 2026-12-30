package se.ductus.absence.resource;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.Operation;
import se.ductus.absence.dto.Absence;
import se.ductus.absence.service.AbsenceService;

import java.util.List;

@Path("/absences")
public class AbsenceResource {

    private final AbsenceService absenceService;

    public AbsenceResource(AbsenceService absenceService) {
        this.absenceService = absenceService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Get a list of all absences.")
    public List<Absence> getAbsences() {
        return absenceService.getAbsences();
    }

    @GET
    @Path("/{studentId}")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Get all of a student's absences.")
    public List<Absence> getAbsences(@QueryParam("studentId") Long studentId) {
        if (studentId <= 0){
            throw  new BadRequestException("Student ID must be greater than 0.");
        }

        return absenceService.getStudentAbsences(studentId);
    }
}
