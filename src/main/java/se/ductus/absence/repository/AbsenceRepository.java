package se.ductus.absence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import se.ductus.absence.dto.Absence;

@ApplicationScoped
public class AbsenceRepository implements PanacheRepository<Absence> {

}
