package com.example.demo.dto;

/** Student data returned by the API, with the department represented by its ID. */
public record StudentResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        Long departmentId
) {
}
