package com.example.demo.service;

import com.example.demo.entity.Enrollment;
import java.util.List;

public interface EnrollmentService {

    Enrollment saveEnrollment(Enrollment enrollment);

    List<Enrollment> getAllEnrollments();

    Enrollment getEnrollmentById(Long id);

    void deleteEnrollment(Long id);
}