package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

/** Request data for creating or replacing a department. */
public record DepartmentRequest(
        @NotBlank String departmentName,
        @NotBlank String faculty
) {
}
