package springboot.universityapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import springboot.universityapp.entity.Student;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    List<Student> findByFirstNameContainingIgnoreCase(String firstName);

    List<Student> findByLastNameContainingIgnoreCase(String lastName);

    List<Student> findByNationalityContainingIgnoreCase(String nationality);

    List<Student> findByGenderIgnoreCase(String gender);

    List<Student> findByFirstNameContainingIgnoreCaseAndLastNameContainingIgnoreCaseAndNationalityContainingIgnoreCase(
            String firstName, String lastName, String nationality
    );

    List<Student> findByFirstNameContainingIgnoreCaseAndLastNameContainingIgnoreCaseAndNationalityContainingIgnoreCaseAndGenderIgnoreCase(
            String firstName, String lastName, String nationality, String gender
    );
}
