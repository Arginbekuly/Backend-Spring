package SIS5.SIS5.mapper;

import SIS5.SIS5.domain.Student;
import SIS5.SIS5.dto.request.StudentCreateDto;
import SIS5.SIS5.dto.response.StudentResponseDto;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    Student toStudent(StudentCreateDto dto);
    StudentResponseDto toStudentResponseDto(Student student);
    List<StudentResponseDto> toStudentResponseDtoList(List<Student> students);
}
