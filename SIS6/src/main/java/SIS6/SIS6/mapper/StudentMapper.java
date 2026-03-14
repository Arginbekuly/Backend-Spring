package SIS6.SIS6.mapper;

import SIS6.SIS6.domain.Student;
import SIS6.SIS6.dto.request.StudentCreateDto;
import SIS6.SIS6.dto.response.StudentResponseDto;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    Student toStudent(StudentCreateDto dto);
    StudentResponseDto toStudentResponseDto(Student student);
    List<StudentResponseDto> toStudentResponseDtoList(List<Student> students);
}
