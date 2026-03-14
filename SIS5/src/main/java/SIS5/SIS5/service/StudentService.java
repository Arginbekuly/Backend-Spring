package SIS5.SIS5.service;

import SIS5.SIS5.domain.Course;
import SIS5.SIS5.domain.Student;
import SIS5.SIS5.dto.request.StudentCreateDto;
import SIS5.SIS5.dto.response.StudentResponseDto;
import SIS5.SIS5.exception.NotFoundExceptionHandler;
import SIS5.SIS5.mapper.StudentMapper;
import SIS5.SIS5.repository.CourseRepository;
import SIS5.SIS5.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentMapper studentMapper;

    public StudentResponseDto createStudent(StudentCreateDto dto) {
        Student student = studentMapper.toStudent(dto);

        Set<Course> courses = new HashSet<>();
        if(dto.coursesIds() != null) {
            for(String courseId : dto.coursesIds()) {
                Course course = courseRepository.findById(courseId)
                        .orElseThrow(() -> new NotFoundExceptionHandler("Course not found: " + courseId));
                courses.add(course);
            }
        }
        student.setCourses(courses);
        studentRepository.save(student);
        return studentMapper.toStudentResponseDto(student);
    }

    public StudentResponseDto getStudentById(String id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundExceptionHandler("Student not found with id: " + id));
        return studentMapper.toStudentResponseDto(student);
    }

    public Page<StudentResponseDto> getAllStudents(Pageable pageable) {
        return studentRepository.findAll(pageable)
                .map(studentMapper::toStudentResponseDto);
    }

    public void deleteStudent(String id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundExceptionHandler("Student not found with id: " + id));
        studentRepository.delete(student);
    }
}