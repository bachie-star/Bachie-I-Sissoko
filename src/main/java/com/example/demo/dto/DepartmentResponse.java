package com.example.demo.dto;

/** Department data returned by the API. */
public record DepartmentResponse(
        Long id,
        String departmentName,
        String faculty
) {
}
