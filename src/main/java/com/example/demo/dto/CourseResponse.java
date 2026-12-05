package com.example.demo.dto;

/** Course data returned by the API. */
public record CourseResponse(
        Long id,
        String courseName,
        String courseCode,
        Integer credits
) {
}
