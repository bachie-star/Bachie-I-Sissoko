package com.example.demo.dto;

/** Enrollment data returned by the API, with related records represented by IDs. */
public record EnrollmentResponse(
        Long id,
        String semester,
        Long studentId,
        Long courseId
) {
}
