package springboot.universityapp.service;

import org.springframework.stereotype.Service;
import springboot.universityapp.api.exception.ResourceNotFoundException;
import springboot.universityapp.api.mapper.DtoMapper;
import springboot.universityapp.api.request.CreateStudentRequest;
import springboot.universityapp.api.response.StudentResponse;
import springboot.universityapp.entity.Faculty;
import springboot.universityapp.entity.Student;
import springboot.universityapp.repository.FacultyRepository;
import springboot.universityapp.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository;

    public StudentService(StudentRepository studentRepository, FacultyRepository facultyRepository) {
        this.studentRepository = studentRepository;
        this.facultyRepository = facultyRepository;
    }

    public List<StudentResponse> getAll(String searchName, String searchSurname, String searchNationality, String searchGender) {
        if(searchGender.isBlank()) {
            return studentRepository.findByFirstNameContainingIgnoreCaseAndLastNameContainingIgnoreCaseAndNationalityContainingIgnoreCase(
                    searchName, searchSurname, searchNationality
            )
                    .stream()
                    .map(DtoMapper::toStudentResponse)
                    .toList();
        } else {
            return studentRepository.findByFirstNameContainingIgnoreCaseAndLastNameContainingIgnoreCaseAndNationalityContainingIgnoreCaseAndGenderIgnoreCase(
                    searchName, searchSurname, searchNationality, searchGender
            )
                    .stream()
                    .map(DtoMapper::toStudentResponse)
                    .toList();
        }
    }

    public StudentResponse getById(Integer studentId) {
        return studentRepository.findById(studentId)
                .map(DtoMapper::toStudentResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Student with ID " + studentId + " was not found!"));
    }

    public StudentResponse create(CreateStudentRequest request) {
        final Student student = new Student();
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setPlaceOfBirth(request.getPlaceOfBirth());
        student.setNationality(request.getNationality());
        student.setGender(request.getGender());
        student.setEmail(request.getEmail());

        if(request.getFacultyId() != null) {
            final Faculty faculty = facultyRepository.findById(request.getFacultyId())
                    .orElseThrow(() -> new ResourceNotFoundException("Faculty with ID " + request.getFacultyId() + " was not found!"));

            student.setFaculty(faculty);
        } else {
            student.setFaculty(null);
        }

        return DtoMapper.toStudentResponse(studentRepository.save(student));
    }

    public StudentResponse update(Integer studentId, CreateStudentRequest request) {
        final Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student with ID " + studentId + " was not found!"));

        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setPlaceOfBirth(request.getPlaceOfBirth());
        student.setNationality(request.getNationality());
        student.setGender(request.getGender());
        student.setEmail(request.getEmail());

        return DtoMapper.toStudentResponse(studentRepository.save(student));
    }

    public void delete(Integer studentId) {
        final Student studentToDelete = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student with ID " + studentId + " was not found!"));

        studentRepository.delete(studentToDelete);
    }
}
