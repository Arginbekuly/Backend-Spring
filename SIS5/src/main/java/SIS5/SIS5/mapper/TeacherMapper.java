package SIS5.SIS5.mapper;

import SIS5.SIS5.domain.Teacher;
import SIS5.SIS5.dto.request.CourseCreateDto;
import SIS5.SIS5.dto.request.TeacherCreateDto;
import SIS5.SIS5.dto.response.TeacherResponseDto;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface TeacherMapper {
    Teacher toTeacher(TeacherCreateDto dto);
    TeacherResponseDto toTeacherResponseDto(Teacher teacher);
    List<TeacherResponseDto> toCourseResponseDtoList(List<Teacher> teachers);
}
