package springboot.universityapp.service;

import org.springframework.stereotype.Service;
import springboot.universityapp.api.exception.ResourceNotFoundException;
import springboot.universityapp.api.mapper.DtoMapper;
import springboot.universityapp.api.response.FacultyResponse;
import springboot.universityapp.entity.Faculty;
import springboot.universityapp.repository.FacultyRepository;
import springboot.universityapp.repository.StudentRepository;

import java.util.List;

@Service
public class FacultyService {
    private final FacultyRepository facultyRepository;
    private final StudentRepository studentRepository;

    public FacultyService(FacultyRepository facultyRepository, StudentRepository studentRepository) {
        this.facultyRepository = facultyRepository;
        this.studentRepository = studentRepository;
    }

    public List<FacultyResponse> getAll() {
        return facultyRepository.findAll()
                .stream()
                .map(DtoMapper::toFacultyResponse)
                .toList();
    }

    public FacultyResponse getById(Integer facultyId) {
        return facultyRepository.findById(facultyId)
                .map(DtoMapper::toFacultyResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty with ID " + facultyId + " was not found!"));
    }
}
