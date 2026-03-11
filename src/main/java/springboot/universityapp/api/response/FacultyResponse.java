package springboot.universityapp.api.response;

import java.util.Objects;

public class FacultyResponse {
    private Integer facultyId;
    private String facultyName;
    private Integer studentsCount;

    public FacultyResponse() {}

    public FacultyResponse(Integer facultyId, String facultyName, Integer studentsCount) {
        this.facultyId = facultyId;
        this.facultyName = facultyName;
        this.studentsCount = studentsCount;
    }

    public Integer getFacultyId() {
        return facultyId;
    }

    public void setFacultyId(Integer facultyId) {
        this.facultyId = facultyId;
    }

    public String getFacultyName() {
        return facultyName;
    }

    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
    }

    public Integer getStudentsCount() {
        return studentsCount;
    }

    public void setStudentsCount(Integer studentsCount) {
        this.studentsCount = studentsCount;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        FacultyResponse that = (FacultyResponse) o;
        return Objects.equals(facultyId, that.facultyId) && Objects.equals(facultyName, that.facultyName) && Objects.equals(studentsCount, that.studentsCount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(facultyId, facultyName, studentsCount);
    }
}
