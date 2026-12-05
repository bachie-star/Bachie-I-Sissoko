package com.example.demo;

import com.example.demo.controller.CourseController;
import com.example.demo.controller.DepartmentController;
import com.example.demo.controller.EnrollmentController;
import com.example.demo.controller.StudentController;
import com.example.demo.dto.CourseRequest;
import com.example.demo.dto.CourseResponse;
import com.example.demo.dto.DepartmentRequest;
import com.example.demo.dto.DepartmentResponse;
import com.example.demo.dto.EnrollmentRequest;
import com.example.demo.dto.EnrollmentResponse;
import com.example.demo.dto.StudentRequest;
import com.example.demo.dto.StudentResponse;
import com.example.demo.entity.Course;
import com.example.demo.entity.Department;
import com.example.demo.entity.Enrollment;
import com.example.demo.entity.Student;
import com.example.demo.service.CourseService;
import com.example.demo.service.DepartmentService;
import com.example.demo.service.EnrollmentService;
import com.example.demo.service.StudentService;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ControllerDtoTests {

    @Test
    void studentRequestAndResponseUseDepartmentId() throws ReflectiveOperationException {
        StudentService studentService = mock(StudentService.class);
        DepartmentService departmentService = mock(DepartmentService.class);
        Department department = new Department("Science", "STEM");
        setId(department, 7L);
        when(departmentService.getDepartmentById(7L)).thenReturn(department);
        when(studentService.saveStudent(any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));
        StudentController controller = new StudentController(studentService, departmentService);

        StudentResponse response = controller.saveStudent(
                new StudentRequest("Ada", "Lovelace", "ada@example.com", 7L)
        );

        assertEquals("Ada", response.firstName());
        assertEquals(7L, response.departmentId());
        verify(departmentService).getDepartmentById(7L);
    }

    @Test
    void departmentControllerMapsRequestAndResponse() throws ReflectiveOperationException {
        DepartmentService departmentService = mock(DepartmentService.class);
        when(departmentService.saveDepartment(any(Department.class))).thenAnswer(invocation -> {
            Department department = invocation.getArgument(0);
            setId(department, 4L);
            return department;
        });
        DepartmentController controller = new DepartmentController(departmentService);

        DepartmentResponse response = controller.saveDepartment(
                new DepartmentRequest("Science", "STEM")
        );

        assertEquals(4L, response.id());
        assertEquals("Science", response.departmentName());
    }

    @Test
    void courseControllerMapsRequestAndResponse() throws ReflectiveOperationException {
        CourseService courseService = mock(CourseService.class);
        when(courseService.saveCourse(any(Course.class))).thenAnswer(invocation -> {
            Course course = invocation.getArgument(0);
            setId(course, 9L);
            return course;
        });
        CourseController controller = new CourseController(courseService);

        CourseResponse response = controller.saveCourse(new CourseRequest("Algorithms", "CS101", 3));

        assertEquals(9L, response.id());
        assertEquals("CS101", response.courseCode());
    }

    @Test
    void enrollmentRequestAndResponseUseRelatedIds() throws ReflectiveOperationException {
        EnrollmentService enrollmentService = mock(EnrollmentService.class);
        StudentService studentService = mock(StudentService.class);
        CourseService courseService = mock(CourseService.class);
        Student student = new Student("Ada", "Lovelace", "ada@example.com", null);
        Course course = new Course("Algorithms", "CS101", 3);
        setId(student, 2L);
        setId(course, 5L);
        when(studentService.getStudentById(2L)).thenReturn(student);
        when(courseService.getCourseById(5L)).thenReturn(course);
        when(enrollmentService.saveEnrollment(any(Enrollment.class))).thenAnswer(invocation -> {
            Enrollment enrollment = invocation.getArgument(0);
            setId(enrollment, 11L);
            return enrollment;
        });
        EnrollmentController controller = new EnrollmentController(
                enrollmentService,
                studentService,
                courseService
        );

        EnrollmentResponse response = controller.saveEnrollment(new EnrollmentRequest("Fall 2026", 2L, 5L));

        assertEquals(11L, response.id());
        assertEquals(2L, response.studentId());
        assertEquals(5L, response.courseId());
        verify(studentService).getStudentById(2L);
        verify(courseService).getCourseById(5L);
    }

    @Test
    void enrollmentResponseHandlesExistingRecordsWithoutRelatedEntities() {
        EnrollmentService enrollmentService = mock(EnrollmentService.class);
        EnrollmentController controller = new EnrollmentController(
                enrollmentService,
                mock(StudentService.class),
                mock(CourseService.class)
        );
        when(enrollmentService.getEnrollmentById(12L)).thenReturn(new Enrollment("Spring 2026", null, null));

        EnrollmentResponse response = controller.getEnrollmentById(12L);

        assertNull(response.studentId());
        assertNull(response.courseId());
    }

    private static void setId(Object entity, Long id) throws ReflectiveOperationException {
        Field idField = entity.getClass().getDeclaredField("id");
        idField.setAccessible(true);
        idField.set(entity, id);
    }
}
