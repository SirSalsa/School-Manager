package se.ductus.absence.resource;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.ductus.absence.dto.Absence;
import se.ductus.absence.enums.AbsenceType;
import se.ductus.absence.service.AbsenceService;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


public class AbsenceResourceTest {

    private AbsenceService service;
    private AbsenceResource resource;

    @BeforeEach
    void setupResource(){
        service = mock(AbsenceService.class);
        resource = new AbsenceResource(service);
    }

    @Test
    void returnAbsencesForStudent() {
        // Arrange
        setupResource();
        var expected = List.of(new Absence(
                10L, 1L, "Anna", LocalDate.of(2026, 12, 1),
                Duration.ofMinutes(45), AbsenceType.EXCUSED
        ));
        when(service.getStudentAbsences(1L)).thenReturn(expected);

        // Act
        var actual = resource.getAbsences(1L);

        // Assert
        assertEquals(expected, actual);
    }

    @Test
    void returnEmptyAbsencesForStudent() {
        // Arrange
        setupResource();
        List<Absence> expected = List.of();
        when(service.getStudentAbsences(1L)).thenReturn(expected);

        // Act
        var actual = resource.getAbsences(1L);

        // Assert
        assertEquals(expected, actual);
    }
}
