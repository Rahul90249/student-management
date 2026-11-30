package com.example.student_management;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest
@AutoConfigureMockMvc
class StudentManagementApplicationTests {
    @Autowired MockMvc mockMvc;
    private static final String AUTH = "Basic " + java.util.Base64.getEncoder().encodeToString("admin:admin123".getBytes(java.nio.charset.StandardCharsets.UTF_8));
    @Test void contextLoads() {}
    @Test void helloEndpointReturnsMessage() throws Exception {
        mockMvc.perform(get("/hello")).andExpect(status().isOk()).andExpect(content().string("Hello, Spring Boot!"));
    }
    @Test void invalidStudentDataReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/students").header("Authorization", AUTH).contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"\",\"email\":\"not-an-email\"}"))
            .andExpect(status().isBadRequest()).andExpect(jsonPath("$.name").value("Student name is required"))
            .andExpect(jsonPath("$.email").value("Please provide a valid email address"));
    }
    @Test void security() throws Exception {
        mockMvc.perform(get("/students")).andExpect(status().isUnauthorized());
        mockMvc.perform(get("/students").header("Authorization", "Basic YWRtaW46d3Jvbmc=")).andExpect(status().isUnauthorized());
        mockMvc.perform(get("/students").header("Authorization", AUTH)).andExpect(status().isOk());
    }
    @Autowired com.example.student_management.repository.StudentRepository students;
    @Test void crudSearchAndCourses() throws Exception {
        String email = "labtest@example.com";
        mockMvc.perform(post("/students").header("Authorization", AUTH).contentType(MediaType.APPLICATION_JSON)
            .content("{\"name\":\"Lab Test\",\"email\":\"labtest@example.com\"}" )).andExpect(status().isOk()).andExpect(jsonPath("$.id").isNumber());
        int id = students.findByEmail(email).getFirst().getId();
        try {
            mockMvc.perform(get("/students/{id}", id).header("Authorization", AUTH)).andExpect(status().isOk());
            mockMvc.perform(get("/students/search/name/Lab Test").header("Authorization", AUTH)).andExpect(jsonPath("$[0].id").value(id));
            mockMvc.perform(get("/students/search/name/contains/Lab").header("Authorization", AUTH)).andExpect(status().isOk());
            mockMvc.perform(get("/students/search/email/{email}", email).header("Authorization", AUTH)).andExpect(jsonPath("$[0].id").value(id));
            mockMvc.perform(get("/students/page?page=0&size=2").header("Authorization", AUTH)).andExpect(status().isOk());
            mockMvc.perform(get("/students/sort/name").header("Authorization", AUTH)).andExpect(status().isOk());
            mockMvc.perform(post("/students/{id}/courses", id).header("Authorization", AUTH).contentType(MediaType.APPLICATION_JSON)
                .content("{\"courseName\":\"Enterprise Java\",\"credits\":4}")).andExpect(status().isOk());
            mockMvc.perform(get("/students/{id}", id).header("Authorization", AUTH)).andExpect(jsonPath("$.courses[0].courseName").value("Enterprise Java"));
            mockMvc.perform(get("/courses").header("Authorization", AUTH)).andExpect(status().isOk());
            mockMvc.perform(put("/students/{id}", id).header("Authorization", AUTH).contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Updated Lab\",\"email\":\"labtest@example.com\"}")).andExpect(jsonPath("$.name").value("Updated Lab"));
            mockMvc.perform(delete("/students/{id}", id).header("Authorization", AUTH)).andExpect(status().isOk());
            mockMvc.perform(get("/students/{id}", id).header("Authorization", AUTH)).andExpect(status().isNotFound());
        } finally { if (students.existsById(id)) students.deleteById(id); }
    }
}
