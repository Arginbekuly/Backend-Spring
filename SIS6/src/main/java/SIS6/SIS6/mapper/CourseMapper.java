package SIS6.SIS6.mapper;

import SIS6.SIS6.domain.Course;
import SIS6.SIS6.dto.request.CourseCreateDto;
import SIS6.SIS6.dto.response.CourseResponseDto;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseMapper {
    Course toCourse(CourseCreateDto dto);
    CourseResponseDto toCourseResponseDto(Course course);
    List<CourseResponseDto> toCourseResponseDtoList(List<Course> courses);
}
