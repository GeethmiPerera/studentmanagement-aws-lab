
package com.lab.studentmanagement.controller;

import com.lab.studentmanagement.dto.StudentDTO;
import com.lab.studentmanagement.entity.Student;
import com.lab.studentmanagement.service.StudentService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Convert Student entity to DTO
    private StudentDTO toDTO(Student student) {
        return new StudentDTO(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getCourse()
        );
    }

    // Convert DTO to Student entity
    private Student toEntity(StudentDTO dto) {
        Student student = new Student();
        student.setName(dto.name());
        student.setEmail(dto.email());
        student.setCourse(dto.course());
        return student;
    }

    // Get all students
    @GetMapping
    public List<StudentDTO> getAllStudents() {
        return studentService.getAllStudents()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public StudentDTO getStudentById(@PathVariable Long id) {
        return toDTO(studentService.getStudentById(id));
    }

    // Add a new student
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentDTO addStudent(
            @Valid @RequestBody StudentDTO studentDTO) {

        Student student = toEntity(studentDTO);
        Student savedStudent = studentService.addStudent(student);

        return toDTO(savedStudent);
    }

    // Update student
    @PutMapping("/{id}")
    public StudentDTO updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentDTO studentDTO) {

        Student student = toEntity(studentDTO);
        Student updatedStudent = studentService.updateStudent(id, student);

        return toDTO(updatedStudent);
    }

    // Delete student
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }
}
