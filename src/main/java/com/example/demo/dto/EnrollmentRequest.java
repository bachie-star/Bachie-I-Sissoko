package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/** Request data for enrollment, using IDs to reference its student and course. */
public record EnrollmentRequest(
        @NotBlank String semester,
        @NotNull @Positive Long studentId,
        @NotNull @Positive Long courseId
) {
}
