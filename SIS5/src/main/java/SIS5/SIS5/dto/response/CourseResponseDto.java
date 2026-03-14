package SIS5.SIS5.dto.response;

import java.time.LocalDateTime;
import java.util.Set;

public record CourseResponseDto(

        String id,
        Set<StudentShortDto> students,
        Set<TeacherShortDto> teachers,
        String discipline,
        String description,
        Integer credits,
        Boolean isActive,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) { }