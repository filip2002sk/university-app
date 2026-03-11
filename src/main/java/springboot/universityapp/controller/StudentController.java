package springboot.universityapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import springboot.universityapp.api.request.CreateStudentRequest;
import springboot.universityapp.api.response.StudentResponse;
import springboot.universityapp.entity.Student;
import springboot.universityapp.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("api/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<List<StudentResponse>> getStudents(
            @RequestParam(required = false, defaultValue = "")
            String searchName,
            @RequestParam(required = false, defaultValue = "")
            String searchSurname,
            @RequestParam(required = false, defaultValue = "")
            String searchNationality,
            @RequestParam(required = false, defaultValue = "")
            String searchGender
    ) {
        return ResponseEntity.ok(studentService.getAll(searchName, searchSurname, searchNationality, searchGender));
    }

    @GetMapping("{studentId}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable Integer studentId) {
        return ResponseEntity.ok(studentService.getById(studentId));
    }

    @PostMapping
    public ResponseEntity<StudentResponse> createStudent(
            @RequestBody CreateStudentRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(studentService.create(request));
    }

    @PutMapping("{studentId}")
    public ResponseEntity<Void> updateStudent(
            @PathVariable Integer studentId,
            @RequestBody CreateStudentRequest request
    ) {
        studentService.update(studentId, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("{studentId}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Integer studentId) {
        studentService.delete(studentId);
        return ResponseEntity.ok().build();
    }
}
