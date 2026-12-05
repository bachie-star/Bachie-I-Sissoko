package com.example.demo.controller;

import com.example.demo.dto.StudentRequest;
import com.example.demo.dto.StudentResponse;
import com.example.demo.entity.Department;
import com.example.demo.entity.Student;
import com.example.demo.service.DepartmentService;
import com.example.demo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final DepartmentService departmentService;

    public StudentController(StudentService studentService, DepartmentService departmentService) {
        this.studentService = studentService;
        this.departmentService = departmentService;
    }

    // CREATE student
    @PostMapping
    public StudentResponse saveStudent(@Valid @RequestBody StudentRequest request) {
        return toResponse(studentService.saveStudent(toEntity(request)));
    }

    // READ all students
    @GetMapping
    public List<StudentResponse> getAllStudents() {
        return studentService.getAllStudents().stream()
                .map(this::toResponse)
                .toList();
    }

    // READ student by ID
    @GetMapping("/{id}")
    public StudentResponse getStudentById(@PathVariable Long id) {
        return toResponse(studentService.getStudentById(id));
    }

    // UPDATE student
    @PutMapping("/{id}")
    public StudentResponse updateStudent(@PathVariable Long id, @Valid @RequestBody StudentRequest request) {
        Student existing = studentService.getStudentById(id);

        existing.setFirstName(request.firstName());
        existing.setLastName(request.lastName());
        existing.setEmail(request.email());
        existing.setDepartment(findDepartment(request.departmentId()));

        return toResponse(studentService.saveStudent(existing));
    }

    // DELETE student
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

    private Student toEntity(StudentRequest request) {
        return new Student(
                request.firstName(),
                request.lastName(),
                request.email(),
                findDepartment(request.departmentId())
        );
    }

    private Department findDepartment(Long departmentId) {
        return departmentId == null ? null : departmentService.getDepartmentById(departmentId);
    }

    private StudentResponse toResponse(Student student) {
        Long departmentId = student.getDepartment() == null ? null : student.getDepartment().getId();
        return new StudentResponse(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                departmentId
        );
    }
}