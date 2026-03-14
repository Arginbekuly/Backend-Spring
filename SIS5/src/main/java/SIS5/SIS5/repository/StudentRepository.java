package SIS5.SIS5.repository;

import SIS5.SIS5.domain.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,String> {
}
