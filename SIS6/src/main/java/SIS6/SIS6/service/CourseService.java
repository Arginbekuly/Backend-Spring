package SIS6.SIS6.service;

import SIS6.SIS6.domain.Course;
import SIS6.SIS6.domain.Student;
import SIS6.SIS6.domain.Teacher;
import SIS6.SIS6.dto.request.CourseCreateDto;
import SIS6.SIS6.dto.response.CourseResponseDto;
import SIS6.SIS6.exception.NotFoundExceptionHandler;
import SIS6.SIS6.mapper.CourseMapper;
import SIS6.SIS6.repository.CourseRepository;
import SIS6.SIS6.repository.StudentRepository;
import SIS6.SIS6.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final CourseMapper courseMapper;

    public CourseResponseDto createCourse(CourseCreateDto dto) {

        Set<Student> students = getStudents(dto.studentIds());
        Set<Teacher> teachers = getTeachers(dto.teacherIds());

        Course course = Course.builder()
                .discipline(dto.discipline())
                .credits(dto.credits())
                .description(dto.description())
                .students(students)
                .teachers(teachers)
                .isActive(true)
                .build();

        courseRepository.save(course);

        return courseMapper.toCourseResponseDto(course);
    }

    public CourseResponseDto getCourseById(String id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundExceptionHandler("Course not found with id: " + id));

        return courseMapper.toCourseResponseDto(course);
    }

    public List<CourseResponseDto> getAllCourses() {

        List<Course> courses = courseRepository.findAll();
        return courseMapper.toCourseResponseDtoList(courses);
    }

    public void deleteCourse(String id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundExceptionHandler("Course not found with id: " + id));

        courseRepository.delete(course);
    }

    public CourseResponseDto updateCourse(String id, CourseCreateDto dto) {

        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundExceptionHandler("Course not found with id: " + id));

        Set<Student> students = getStudents(dto.studentIds());
        Set<Teacher> teachers = getTeachers(dto.teacherIds());

        Course updatedCourse = existingCourse.builder()
                .discipline(dto.discipline())
                .credits(dto.credits())
                .description(dto.description())
                .students(students)
                .teachers(teachers)
                .build();

        courseRepository.save(updatedCourse);

        return courseMapper.toCourseResponseDto(updatedCourse);
    }

    private Set<Student> getStudents(Set<String> studentIds) {

        Set<Student> students = new HashSet<>();

        if (studentIds != null) {
            for (String id : studentIds) {
                Student student = studentRepository.findById(id)
                        .orElseThrow(() ->
                                new NotFoundExceptionHandler("Student not found: " + id));
                students.add(student);
            }
        }

        return students;
    }

    private Set<Teacher> getTeachers(Set<String> teacherIds) {

        Set<Teacher> teachers = new HashSet<>();

        if (teacherIds != null) {
            for (String id : teacherIds) {
                Teacher teacher = teacherRepository.findById(id)
                        .orElseThrow(() ->
                                new NotFoundExceptionHandler("Teacher not found: " + id));
                teachers.add(teacher);
            }
        }

        return teachers;
    }
}