package SIS5.SIS5.mapper;

import SIS5.SIS5.domain.Course;
import SIS5.SIS5.dto.request.CourseCreateDto;
import SIS5.SIS5.dto.response.CourseResponseDto;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseMapper {
    Course toCourse(CourseCreateDto dto);
    CourseResponseDto toCourseResponseDto(Course course);
    List<CourseResponseDto> toCourseResponseDtoList(List<Course> courses);
}
