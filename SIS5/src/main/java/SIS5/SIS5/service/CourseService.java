package SIS5.SIS5.service;

import SIS5.SIS5.domain.Course;
import SIS5.SIS5.domain.Student;
import SIS5.SIS5.domain.Teacher;
import SIS5.SIS5.dto.request.CourseCreateDto;
import SIS5.SIS5.dto.response.CourseResponseDto;
import SIS5.SIS5.exception.NotFoundExceptionHandler;
import SIS5.SIS5.mapper.CourseMapper;
import SIS5.SIS5.repository.CourseRepository;
import SIS5.SIS5.repository.StudentRepository;
import SIS5.SIS5.repository.TeacherRepository;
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