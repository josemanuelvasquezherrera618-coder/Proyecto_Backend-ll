package co.Proyecto_Backendll.controller.dto.Response;

import co.Proyecto_Backendll.domain.Student;
import java.time.LocalDate;

public record StudentResponseDto(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phone, // 1. Agregamos el teléfono aquí
        LocalDate birthDate
) {

    public static StudentResponseDto from(Student student) {
        return new StudentResponseDto(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getPhone(), // 2. Mapeamos el teléfono desde la entidad
                student.getBirthDate()
        );
    }
}

