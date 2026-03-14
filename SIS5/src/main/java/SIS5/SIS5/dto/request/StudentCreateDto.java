package SIS5.SIS5.dto.request;

import SIS5.SIS5.domain.Course;
import jakarta.validation.constraints.*;

import java.util.Set;

public record StudentCreateDto(

        @NotBlank
        @Size(min = 6, max = 12)
        String id,

        Set<
                    @NotNull
                    @Pattern(
                            regexp = "^[A-Z0-9_-]{2,30}$",
                            message = "Prerequisite id must be like CS101 or CS_101"
                    ) String
                    > coursesIds,

        @NotBlank(message = "First name must not be blank")
        @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
        String name,

        @NotBlank(message = "Last name must not be blank")
        @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
        String surname,

        @Email(message = "Email must be valid")
        @NotBlank(message = "Email must not be blank")
        String email,

        @NotBlank(message = "Phone number must not be blank")
        @Size(min = 7, max = 11, message = "Phone number must be between 7 and 11 characters")
        String phoneNumber,

        @NotNull(message = "Year of study is required")
        @Positive(message = "Year of study must be a positive number")
        Integer yearOfStudy,

        @NotNull(message = "GPA is required")
        @Positive(message = "GPA must be a positive number")
        Float gpa
) {}