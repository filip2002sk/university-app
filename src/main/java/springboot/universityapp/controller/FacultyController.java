package springboot.universityapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import springboot.universityapp.api.response.FacultyResponse;
import springboot.universityapp.entity.Faculty;
import springboot.universityapp.service.FacultyService;

import java.util.List;

@RestController
@RequestMapping("api/faculties")
public class FacultyController {
    private final FacultyService facultyService;

    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    @GetMapping
    public ResponseEntity<List<FacultyResponse>> getFaculties() {
        return ResponseEntity.ok(facultyService.getAll());
    }

    @GetMapping("{facultyId}")
    public ResponseEntity<FacultyResponse> getFacultyById(@PathVariable Integer facultyId) {
        return ResponseEntity.ok(facultyService.getById(facultyId));
    }
}
