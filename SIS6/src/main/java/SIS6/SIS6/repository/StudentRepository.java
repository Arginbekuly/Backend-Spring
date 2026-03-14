package SIS6.SIS6.repository;

import SIS6.SIS6.domain.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,String> {
}
