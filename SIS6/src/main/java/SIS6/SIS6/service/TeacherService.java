package SIS6.SIS6.service;

import SIS6.SIS6.domain.Course;
import SIS6.SIS6.domain.Teacher;
import SIS6.SIS6.dto.request.TeacherCreateDto;
import SIS6.SIS6.dto.response.TeacherResponseDto;
import SIS6.SIS6.exception.NotFoundExceptionHandler;
import SIS6.SIS6.mapper.TeacherMapper;
import SIS6.SIS6.repository.CourseRepository;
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
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;
    private final TeacherMapper teacherMapper;

    public TeacherResponseDto createTeacher(TeacherCreateDto dto) {
        Teacher teacher = teacherMapper.toTeacher(dto);

        Set<Course> courses = new HashSet<>();
        if(dto.coursesIds() != null) {
            for(String courseId : dto.coursesIds()) {
                Course course = courseRepository.findById(courseId)
                        .orElseThrow(() -> new NotFoundExceptionHandler("Course not found: " + courseId));
                courses.add(course);
            }
        }
        teacher.setCourses(courses);

        teacherRepository.save(teacher);
        return teacherMapper.toTeacherResponseDto(teacher);
    }

    public TeacherResponseDto getTeacherById(String id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new NotFoundExceptionHandler("Teacher not found with id: " + id));
        return teacherMapper.toTeacherResponseDto(teacher);
    }

    public List<TeacherResponseDto> getAllTeachers() {
        List<Teacher> teachers = teacherRepository.findAll();
        return teacherMapper.toCourseResponseDtoList(teachers);
    }

    public void deleteTeacher(String id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new NotFoundExceptionHandler("Teacher not found with id: " + id));
        teacherRepository.delete(teacher);
    }
}