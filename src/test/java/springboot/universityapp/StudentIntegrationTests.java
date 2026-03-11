package springboot.universityapp;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import springboot.universityapp.api.exception.ResourceNotFoundException;
import springboot.universityapp.api.request.CreateStudentRequest;
import springboot.universityapp.entity.Student;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class StudentIntegrationTests {
    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void getAllStudents() {
        final ResponseEntity<List<Student>> response = restTemplate.exchange(
                "/api/students",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().size() >= 13);
    }

    @Test
    void getStudentById() {
        final CreateStudentRequest request = new CreateStudentRequest(
                "Omar",
                "Emad",
                LocalDate.of(2002, 3, 9),
                "Jerusalem, Israel",
                "Hebrew",
                "Male",
                "omaremad93@gmail.com",
                3
        );

        final ResponseEntity<Student> postResponse = restTemplate.postForEntity(
                "/api/students",
                request,
                Student.class
        );

        assertEquals(HttpStatus.CREATED, postResponse.getStatusCode());
        assertNotNull(postResponse.getBody());
        final Student createdStudent = postResponse.getBody();

        final ResponseEntity<Student> getResponse = restTemplate.getForEntity(
                "/api/students/" + createdStudent.getStudentId(),
                Student.class
        );

        assertEquals(HttpStatus.OK, getResponse.getStatusCode());
        assertNotNull(getResponse.getBody());

        final Student student = getResponse.getBody();
        assertEquals(createdStudent.getStudentId(), student.getStudentId());
        assertEquals(createdStudent.getFirstName(), student.getFirstName());
        assertEquals(createdStudent.getLastName(), student.getLastName());
        assertEquals(createdStudent.getDateOfBirth(), student.getDateOfBirth());
        assertEquals(createdStudent.getPlaceOfBirth(), student.getPlaceOfBirth());
        assertEquals(createdStudent.getNationality(), student.getNationality());
        assertEquals(createdStudent.getGender(), student.getGender());
        assertEquals(createdStudent.getEmail(), student.getEmail());
    }

    @Test
    void getNonExistingStudent() {
        final ResponseEntity<ResourceNotFoundException> getResponse = restTemplate.getForEntity(
                "/api/students/99",
                ResourceNotFoundException.class
        );

        assertEquals(HttpStatus.NOT_FOUND, getResponse.getStatusCode());
    }

    @Test
    void createStudent() {
        final CreateStudentRequest request = new CreateStudentRequest(
                "Robert",
                "Petryak",
                LocalDate.of(2002, 5, 2),
                "Warsaw, Poland",
                "Polish",
                "Male",
                "rpetryak25@protonmail.com",
                3
        );

        final ResponseEntity<Student> postResponse = restTemplate.postForEntity(
                "/api/students",
                request,
                Student.class
        );

        assertEquals(HttpStatus.CREATED, postResponse.getStatusCode());
        assertNotNull(postResponse.getBody());

        final Student student = postResponse.getBody();
        assertEquals(request.getFirstName(), student.getFirstName());
        assertEquals(request.getLastName(), student.getLastName());
        assertEquals(request.getDateOfBirth(), student.getDateOfBirth());
        assertEquals(request.getPlaceOfBirth(), student.getPlaceOfBirth());
        assertEquals(request.getNationality(), student.getNationality());
        assertEquals(request.getGender(), student.getGender());
        assertEquals(request.getEmail(), student.getEmail());
    }

    @Test
    void updateStudent() {
        final CreateStudentRequest request = new CreateStudentRequest(
                "Natasha",
                "Kumanova",
                LocalDate.of(2002, 2, 8),
                "Moscow, Russian Federation",
                "Russian",
                "Female",
                "kumanovaa28@yandex.ru",
                2
        );

        final ResponseEntity<Student> postResponse = restTemplate.postForEntity(
                "/api/students",
                request,
                Student.class
        );

        assertEquals(HttpStatus.CREATED, postResponse.getStatusCode());
        assertNotNull(postResponse.getBody());
        final Student createdStudent = postResponse.getBody();

        final CreateStudentRequest updateRequest = new CreateStudentRequest(
                "Rebecca",
                "Sprunger",
                LocalDate.of(2002, 6, 9),
                "Hamburg, Germany",
                "German",
                "Female",
                "sprungrebecca69@yahoo.com",
                1
        );

        final ResponseEntity<Void> updateResponse = restTemplate.exchange(
                "/api/students/" + createdStudent.getStudentId(),
                HttpMethod.PUT,
                new HttpEntity<>(updateRequest),
                Void.class
        );

        assertEquals(HttpStatus.OK, updateResponse.getStatusCode());

        final ResponseEntity<Student> getResponse = restTemplate.getForEntity(
                "/api/students/" + createdStudent.getStudentId(),
                Student.class
        );

        assertEquals(HttpStatus.OK, getResponse.getStatusCode());
        assertNotNull(getResponse.getBody());

        final Student updatedStudent = getResponse.getBody();
        assertEquals(createdStudent.getStudentId(), updatedStudent.getStudentId());
        assertEquals(updateRequest.getFirstName(), updatedStudent.getFirstName());
        assertEquals(updateRequest.getLastName(), updatedStudent.getLastName());
        assertEquals(updateRequest.getDateOfBirth(), updatedStudent.getDateOfBirth());
        assertEquals(updateRequest.getPlaceOfBirth(), updatedStudent.getPlaceOfBirth());
        assertEquals(updateRequest.getNationality(), updatedStudent.getNationality());
        assertEquals(updateRequest.getGender(), updatedStudent.getGender());
        assertEquals(updateRequest.getEmail(), updatedStudent.getEmail());
    }

    @Test
    void updateNonExistingStudent() {
        final CreateStudentRequest request = new CreateStudentRequest(
                "Maria",
                "Fabrini",
                LocalDate.of(2001, 10, 21),
                "Palermo, Italy",
                "Italian",
                "Female",
                "mfabrini2110@gmail.com",
                4
        );

        final ResponseEntity<ResourceNotFoundException> updateResponse = restTemplate.exchange(
                "/api/students/99",
                HttpMethod.PUT,
                new HttpEntity<>(request),
                ResourceNotFoundException.class
        );

        assertEquals(HttpStatus.NOT_FOUND, updateResponse.getStatusCode());
    }

    @Test
    void deleteStudent() {
        final CreateStudentRequest request = new CreateStudentRequest(
                "Riad",
                "Muntari",
                LocalDate.of(2001, 10, 1),
                "Birmingham, United Kingdom",
                "Jordan",
                "Male",
                "rmuntari110@gmail.com",
                4
        );

        final ResponseEntity<Student> postResponse = restTemplate.postForEntity(
                "/api/students",
                request,
                Student.class
        );

        assertEquals(HttpStatus.CREATED, postResponse.getStatusCode());
        assertNotNull(postResponse.getBody());
        final Student createdStudent = postResponse.getBody();

        final ResponseEntity<Void> deleteResponse = restTemplate.exchange(
                "/api/students/" + createdStudent.getStudentId(),
                HttpMethod.DELETE,
                null,
                Void.class
        );

        assertEquals(HttpStatus.OK, deleteResponse.getStatusCode());

        final ResponseEntity<ResourceNotFoundException> getResponse = restTemplate.exchange(
                "/api/students/" + createdStudent.getStudentId(),
                HttpMethod.GET,
                null,
                ResourceNotFoundException.class
        );

        assertEquals(HttpStatus.NOT_FOUND, getResponse.getStatusCode());
    }


}
