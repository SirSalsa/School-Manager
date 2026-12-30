package se.ductus.absence.resource;

import jakarta.ws.rs.BadRequestException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.ductus.absence.dto.Absence;
import se.ductus.absence.enums.AbsenceType;
import se.ductus.absence.service.AbsenceService;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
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
    void returnAllAbsences() {
        // Arrange
        setupResource();
        var expected = List.of(
                new Absence(
                        10L, 1L, "Anna", LocalDate.of(2026, 12, 1),
                        Duration.ofMinutes(45), AbsenceType.EXCUSED
                ),
                new Absence(
                        11L, 2L, "Erik", LocalDate.of(2026, 12, 2),
                        Duration.ofMinutes(30), AbsenceType.UNEXCUSED
                )
        );

        when(service.getAbsences()).thenReturn(expected);

        // Act
        var actual = resource.getAbsences();

        // Assert
        assertEquals(expected, actual);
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

    @Test
    void throwBadRequestForInvalidStudent() {
        // Arrange
        setupResource();

        // Act + Assert
        var exception = assertThrowsExactly(
                BadRequestException.class,
                () -> resource.getAbsences(-1L)
        );

        assertEquals("Student ID must be greater than 0.", exception.getMessage());
    }
}
