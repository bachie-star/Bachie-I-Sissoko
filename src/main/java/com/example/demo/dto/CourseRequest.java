package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/** Request data for creating or replacing a course. */
public record CourseRequest(
        @NotBlank String courseName,
        @NotBlank String courseCode,
        @NotNull @Positive Integer credits
) {
}
