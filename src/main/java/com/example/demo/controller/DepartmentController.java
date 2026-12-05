package com.example.demo.controller;

import com.example.demo.dto.DepartmentRequest;
import com.example.demo.dto.DepartmentResponse;
import com.example.demo.entity.Department;
import com.example.demo.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    // CREATE department
    @PostMapping
    public DepartmentResponse saveDepartment(@Valid @RequestBody DepartmentRequest request) {
        return toResponse(departmentService.saveDepartment(toEntity(request)));
    }

    // READ all departments
    @GetMapping
    public List<DepartmentResponse> getAllDepartments() {
        return departmentService.getAllDepartments().stream()
                .map(this::toResponse)
                .toList();
    }

    // READ department by ID
    @GetMapping("/{id}")
    public DepartmentResponse getDepartmentById(@PathVariable Long id) {
        return toResponse(departmentService.getDepartmentById(id));
    }

    // UPDATE department
    @PutMapping("/{id}")
    public DepartmentResponse updateDepartment(@PathVariable Long id, @Valid @RequestBody DepartmentRequest request) {
        Department existing = departmentService.getDepartmentById(id);

        existing.setDepartmentName(request.departmentName());
        existing.setFaculty(request.faculty());

        return toResponse(departmentService.saveDepartment(existing));
    }

    // DELETE department
    @DeleteMapping("/{id}")
    public void deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
    }

    private Department toEntity(DepartmentRequest request) {
        return new Department(request.departmentName(), request.faculty());
    }

    private DepartmentResponse toResponse(Department department) {
        return new DepartmentResponse(
                department.getId(),
                department.getDepartmentName(),
                department.getFaculty()
        );
    }
}