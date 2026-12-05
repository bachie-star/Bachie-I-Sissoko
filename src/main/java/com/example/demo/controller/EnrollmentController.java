package com.example.demo.controller;

import com.example.demo.dto.EnrollmentRequest;
import com.example.demo.dto.EnrollmentResponse;
import com.example.demo.entity.Enrollment;
import com.example.demo.service.CourseService;
import com.example.demo.service.EnrollmentService;
import com.example.demo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentController(
            EnrollmentService enrollmentService,
            StudentService studentService,
            CourseService courseService
    ) {
        this.enrollmentService = enrollmentService;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    // CREATE enrollment
    @PostMapping
    public EnrollmentResponse saveEnrollment(@Valid @RequestBody EnrollmentRequest request) {
        return toResponse(enrollmentService.saveEnrollment(toEntity(request)));
    }

    // READ all enrollments
    @GetMapping
    public List<EnrollmentResponse> getAllEnrollments() {
        return enrollmentService.getAllEnrollments().stream()
                .map(this::toResponse)
                .toList();
    }

    // READ enrollment by ID
    @GetMapping("/{id}")
    public EnrollmentResponse getEnrollmentById(@PathVariable Long id) {
        return toResponse(enrollmentService.getEnrollmentById(id));
    }

    // UPDATE enrollment
    @PutMapping("/{id}")
    public EnrollmentResponse updateEnrollment(@PathVariable Long id, @Valid @RequestBody EnrollmentRequest request) {
        Enrollment existing = enrollmentService.getEnrollmentById(id);

        existing.setSemester(request.semester());
        existing.setStudent(studentService.getStudentById(request.studentId()));
        existing.setCourse(courseService.getCourseById(request.courseId()));

        return toResponse(enrollmentService.saveEnrollment(existing));
    }

    // DELETE enrollment
    @DeleteMapping("/{id}")
    public void deleteEnrollment(@PathVariable Long id) {
        enrollmentService.deleteEnrollment(id);
    }

    private Enrollment toEntity(EnrollmentRequest request) {
        return new Enrollment(
                request.semester(),
                studentService.getStudentById(request.studentId()),
                courseService.getCourseById(request.courseId())
        );
    }

    private EnrollmentResponse toResponse(Enrollment enrollment) {
        Long studentId = enrollment.getStudent() == null ? null : enrollment.getStudent().getId();
        Long courseId = enrollment.getCourse() == null ? null : enrollment.getCourse().getId();
        return new EnrollmentResponse(
                enrollment.getId(),
                enrollment.getSemester(),
                studentId,
                courseId
        );
    }
}