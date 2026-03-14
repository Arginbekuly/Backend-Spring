package SIS5.SIS5.repository;

import SIS5.SIS5.domain.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface CourseRepository extends JpaRepository<Course,String> {
}
