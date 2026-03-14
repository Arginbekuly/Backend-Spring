package SIS6.SIS6.dto.response;

import java.time.LocalDateTime;
import java.util.Set;

public record TeacherResponseDto(

        String id,
        Set<CourseShortDto> courses,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        Boolean isActive,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) { }