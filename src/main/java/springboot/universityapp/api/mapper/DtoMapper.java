package springboot.universityapp.api.mapper;

import springboot.universityapp.api.response.FacultyResponse;
import springboot.universityapp.api.response.StudentResponse;
import springboot.universityapp.entity.Faculty;
import springboot.universityapp.entity.Student;

public class DtoMapper {
    public static FacultyResponse toFacultyResponse(Faculty faculty) {
        final FacultyResponse response = new FacultyResponse();
        response.setFacultyId(faculty.getFacultyId());
        response.setFacultyName(faculty.getFacultyName());
        response.setStudentsCount(faculty.getStudents().size());
        return response;
    }

    public static StudentResponse toStudentResponse(Student student) {
        final StudentResponse response = new StudentResponse();
        response.setStudentId(student.getStudentId());
        response.setFirstName(student.getFirstName());
        response.setLastName(student.getLastName());
        response.setDateOfBirth(student.getDateOfBirth());
        response.setPlaceOfBirth(student.getPlaceOfBirth());
        response.setNationality(student.getNationality());
        response.setGender(student.getGender());
        response.setEmail(student.getEmail());
        response.setFacultyName(student.getFaculty() != null ? student.getFaculty().getFacultyName() : null);
        return response;
    }
}
