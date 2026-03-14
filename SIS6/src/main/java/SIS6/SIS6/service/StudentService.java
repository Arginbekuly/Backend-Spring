package SIS6.SIS6.service;

import SIS6.SIS6.domain.Course;
import SIS6.SIS6.domain.Student;
import SIS6.SIS6.dto.request.StudentCreateDto;
import SIS6.SIS6.dto.response.StudentResponseDto;
import SIS6.SIS6.exception.NotFoundExceptionHandler;
import SIS6.SIS6.mapper.StudentMapper;
import SIS6.SIS6.repository.CourseRepository;
import SIS6.SIS6.repository.StudentRepository;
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