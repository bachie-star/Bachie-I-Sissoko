package com.example.demo.controller;

import com.example.demo.dto.CourseRequest;
import com.example.demo.dto.CourseResponse;
import com.example.demo.entity.Course;
import com.example.demo.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // CREATE course
    @PostMapping
    public CourseResponse saveCourse(@Valid @RequestBody CourseRequest request) {
        return toResponse(courseService.saveCourse(toEntity(request)));
    }

    // READ all courses
    @GetMapping
    public List<CourseResponse> getAllCourses() {
        return courseService.getAllCourses().stream()
                .map(this::toResponse)
                .toList();
    }

    // READ course by ID
    @GetMapping("/{id}")
    public CourseResponse getCourseById(@PathVariable Long id) {
        return toResponse(courseService.getCourseById(id));
    }

    // UPDATE course
    @PutMapping("/{id}")
    public CourseResponse updateCourse(@PathVariable Long id, @Valid @RequestBody CourseRequest request) {
        Course existing = courseService.getCourseById(id);

        existing.setCourseName(request.courseName());
        existing.setCourseCode(request.courseCode());
        existing.setCredits(request.credits());

        return toResponse(courseService.saveCourse(existing));
    }

    // DELETE course
    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
    }

    private Course toEntity(CourseRequest request) {
        return new Course(request.courseName(), request.courseCode(), request.credits());
    }

    private CourseResponse toResponse(Course course) {
        return new CourseResponse(
                course.getId(),
                course.getCourseName(),
                course.getCourseCode(),
                course.getCredits()
        );
    }
}