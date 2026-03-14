package SIS6.SIS6.mapper;

import SIS6.SIS6.domain.Teacher;
import SIS6.SIS6.dto.request.TeacherCreateDto;
import SIS6.SIS6.dto.response.TeacherResponseDto;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface TeacherMapper {
    Teacher toTeacher(TeacherCreateDto dto);
    TeacherResponseDto toTeacherResponseDto(Teacher teacher);
    List<TeacherResponseDto> toCourseResponseDtoList(List<Teacher> teachers);
}
