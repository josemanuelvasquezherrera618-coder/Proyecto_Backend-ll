package co.Proyecto_Backendll.controller.dto;

import co.Proyecto_Backendll.domain.Student;
import java.time.LocalDate;

// 1. Agregamos "String phone" a los parámetros del record
public record CreateStudentDto(String firstName, String lastName, String email, String phone, LocalDate birthDate) {

    public Student toStudent() {
        // 2. Pasamos "this.phone" al constructor de Student (justo antes de birthDate)
        return new Student(null, this.firstName, this.lastName, this.email, this.phone, this.birthDate);
    }
}
