package com.example.demo;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest(properties = {
		"spring.datasource.url=jdbc:h2:mem:student-management-test;DB_CLOSE_DELAY=-1",
		"spring.datasource.username=sa",
		"spring.datasource.password=",
		"spring.jpa.hibernate.ddl-auto=create-drop"
})
class StudentManagementApiApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	void dtoEndpointsSupportCrudValidationAndRelationshipIds() throws Exception {
		long departmentId = createAndGetId("/departments",
				"{\"departmentName\":\"Science\",\"faculty\":\"STEM\"}");
		mockMvc.perform(get("/departments/{id}", departmentId))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.departmentName").value("Science"));

		long studentId = createAndGetId("/students",
				"{\"firstName\":\"Ada\",\"lastName\":\"Lovelace\",\"email\":\"ada@example.com\","
						+ "\"departmentId\":" + departmentId + "}");
		mockMvc.perform(get("/students"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].departmentId").value(departmentId));
		mockMvc.perform(put("/students/{id}", studentId)
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"firstName\":\"Augusta\",\"lastName\":\"Lovelace\","
								+ "\"email\":\"ada@example.com\",\"departmentId\":" + departmentId + "}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.firstName").value("Augusta"));

		long courseId = createAndGetId("/courses",
				"{\"courseName\":\"Algorithms\",\"courseCode\":\"CS101\",\"credits\":3}");
		mockMvc.perform(get("/courses/{id}", courseId))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.courseCode").value("CS101"));
		mockMvc.perform(put("/courses/{id}", courseId)
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"courseName\":\"Advanced Algorithms\","
								+ "\"courseCode\":\"CS101\",\"credits\":4}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.credits").value(4));

		long enrollmentId = createAndGetId("/enrollments",
				"{\"semester\":\"Fall 2026\",\"studentId\":" + studentId + ",\"courseId\":" + courseId + "}");
		mockMvc.perform(get("/enrollments/{id}", enrollmentId))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.studentId").value(studentId))
				.andExpect(jsonPath("$.courseId").value(courseId));
		mockMvc.perform(put("/enrollments/{id}", enrollmentId)
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"semester\":\"Spring 2027\",\"studentId\":"
								+ studentId + ",\"courseId\":" + courseId + "}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.semester").value("Spring 2027"));
		mockMvc.perform(get("/enrollments"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].studentId").value(studentId));

		mockMvc.perform(post("/courses")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"courseName\":\"Invalid\",\"courseCode\":\"BAD\",\"credits\":0}"))
				.andExpect(status().isBadRequest());

		mockMvc.perform(delete("/enrollments/{id}", enrollmentId)).andExpect(status().isOk());
		mockMvc.perform(delete("/courses/{id}", courseId)).andExpect(status().isOk());
		mockMvc.perform(delete("/students/{id}", studentId)).andExpect(status().isOk());
		mockMvc.perform(delete("/departments/{id}", departmentId)).andExpect(status().isOk());
	}

	private long createAndGetId(String path, String requestBody) throws Exception {
		MvcResult result = mockMvc.perform(post(path)
						.contentType(MediaType.APPLICATION_JSON)
						.content(requestBody))
				.andExpect(status().isOk())
				.andReturn();
		Number id = JsonPath.read(result.getResponse().getContentAsString(), "$.id");
		return id.longValue();
	}
}
