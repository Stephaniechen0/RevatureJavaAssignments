package assignment1_reactAPI.com.cts;

import com.cts.App;
import com.cts.model.Student;
import com.cts.repository.StudentRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = App.class)
@AutoConfigureMockMvc
class AppTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private StudentRepository studentRepository;

    @BeforeEach
    void clearStudents() {
        studentRepository.clear();
    }

    @Test
    @DisplayName("RULE-001: Enforce student name length from 3 through 30 characters")
    void validatesStudentNameBoundaries() throws Exception {
        addStudent(student("Amy", 18, "amy@example.com"));
        addStudent(student(repeatedName(30), 60, "max.name@example.com"));
        JsonNode beforeRejectedRequests = getStudents();

        assertRejectedCreate(student(null, 20, "missing-name@example.com"), 400);
        assertRejectedCreate(student("Al", 20, "short@example.com"), 400);
        assertRejectedCreate(student(repeatedName(31), 20, "long@example.com"), 400);
        assertEquals(beforeRejectedRequests, getStudents());
    }

    @Test
    @DisplayName("RULE-002: Accept ages 18 and 60 and reject 17 and 61")
    void validatesAgeBoundaries() throws Exception {
        assertEquals(18, addStudent(student("Young Adult", 18, "age18@example.com"))
                .get("age").asInt());
        assertEquals(60, addStudent(student("Older Adult", 60, "age60@example.com"))
                .get("age").asInt());
        JsonNode beforeRejectedRequests = getStudents();

        assertRejectedCreate(student("Too Young", 17, "age17@example.com"), 400);
        assertRejectedCreate(student("Too Old", 61, "age61@example.com"), 400);
        assertEquals(beforeRejectedRequests, getStudents());
    }

    @Test
    @DisplayName("RULE-003: Reject missing and malformed student email addresses")
    void validatesStudentEmail() throws Exception {
        addStudent(student("Existing Student", 25, "existing@example.com"));
        JsonNode beforeRejectedRequests = getStudents();

        assertRejectedCreate(student("Missing Email", 25, null), 400);
        assertRejectedCreate(student("Malformed Email", 25, "not-an-email"), 400);
        assertEquals(beforeRejectedRequests, getStudents());
    }

    @Test
    @DisplayName("RULE-004: Reject duplicate email addresses regardless of letter case")
    void rejectsCaseInsensitiveDuplicateEmails() throws Exception {
        addStudent(student("First Student", 25, "same@example.com"));
        JsonNode beforeRejectedRequest = getStudents();

        assertRejectedCreate(student("Second Student", 30, "SAME@EXAMPLE.COM"), 409);
        assertEquals(beforeRejectedRequest, getStudents());
    }

    @Test
    @DisplayName("RULE-005: Generate a unique student ID for each created student")
    void generatesUniqueStudentIds() throws Exception {
        Student firstRequest = student("First Student", 22, "first@example.com");
        firstRequest.setId(900L);
        Student secondRequest = student("Second Student", 23, "second@example.com");
        secondRequest.setId(900L);

        JsonNode firstStudent = addStudent(firstRequest);
        JsonNode secondStudent = addStudent(secondRequest);
        assertTrue(firstStudent.hasNonNull("id"));
        assertTrue(secondStudent.hasNonNull("id"));
        long firstId = firstStudent.get("id").asLong();
        long secondId = secondStudent.get("id").asLong();

        assertNotEquals(900L, firstId);
        assertNotEquals(900L, secondId);
        assertNotEquals(firstId, secondId);
    }

    @Test
    @DisplayName("RULE-006: Return 404 when getting or deleting a missing student")
    void returnsNotFoundForMissingStudent() throws Exception {
        JsonNode beforeRejectedGet = getStudents();
        mockMvc.perform(get("/students/{id}", Long.MAX_VALUE))
                .andExpect(status().isNotFound());
        assertEquals(beforeRejectedGet, getStudents());

        JsonNode beforeRejectedDelete = getStudents();
        mockMvc.perform(delete("/students/{id}", Long.MAX_VALUE))
                .andExpect(status().isNotFound());
        assertEquals(beforeRejectedDelete, getStudents());
    }

    @Test
    @DisplayName("RULE-007: Rejected requests leave existing student records unchanged")
    void rejectedRequestDoesNotChangeExistingRecords() throws Exception {
        JsonNode existingStudent = addStudent(student("Existing Student", 28, "stable@example.com"));
        JsonNode beforeRejectedRequest = getStudents();

        assertRejectedCreate(student("Invalid Student", 17, "invalid@example.com"), 400);

        assertEquals(beforeRejectedRequest, getStudents());
        mockMvc.perform(get("/students/{id}", existingStudent.get("id").asLong()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Existing Student"))
                .andExpect(jsonPath("$.age").value(28))
                .andExpect(jsonPath("$.email").value("stable@example.com"));
    }

    @Test
    @DisplayName("RULE-006: Return students and an empty collection with HTTP 200")
    void retrievesStudentCollections() throws Exception {
        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());

        JsonNode createdStudent = addStudent(student("Listed Student", 21, "listed@example.com"));
        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(createdStudent.get("id").asLong()))
                .andExpect(jsonPath("$[0].name").value("Listed Student"));

        mockMvc.perform(get("/students/{id}", createdStudent.get("id").asLong()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("listed@example.com"));
    }

    @Test
    @DisplayName("RULE-006: Delete an existing student with HTTP 204")
    void deletesExistingStudent() throws Exception {
        long id = addStudent(student("Student to Delete", 24, "delete@example.com"))
                .get("id").asLong();

        mockMvc.perform(delete("/students/{id}", id))
                .andExpect(status().isNoContent());
        mockMvc.perform(get("/students/{id}", id))
                .andExpect(status().isNotFound());
    }

    private JsonNode addStudent(Student student) throws Exception {
        String response = mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();
        return objectMapper.readTree(response);
    }

    private void assertRejectedCreate(Student student, int expectedStatus) throws Exception {
        JsonNode beforeRejectedRequest = getStudents();
        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().is(expectedStatus));
        assertEquals(beforeRejectedRequest, getStudents());
    }

    private JsonNode getStudents() throws Exception {
        String response = mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();
        return objectMapper.readTree(response);
    }

    private Student student(String name, Integer age, String email) {
        return new Student(null, name, age, email);
    }

    private String repeatedName(int length) {
        return String.join("", Collections.nCopies(length, "A"));
    }
}
