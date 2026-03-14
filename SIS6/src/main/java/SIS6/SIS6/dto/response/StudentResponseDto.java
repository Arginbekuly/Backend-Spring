package SIS6.SIS6.dto.response;

import java.time.LocalDateTime;
import java.util.Set;

public record StudentResponseDto(

        String id,
        Set<CourseShortDto> courses,
        String name,
        String surname,
        String email,
        String phoneNumber,
        Integer yearOfStudy,
        Float gpa,
        Boolean isActive,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
)
{}