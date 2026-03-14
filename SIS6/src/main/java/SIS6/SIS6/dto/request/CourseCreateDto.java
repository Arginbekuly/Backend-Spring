package SIS6.SIS6.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record CourseCreateDto(
        @NotBlank
        @Size(min = 6, max = 12)
        String id,

        Set<
                @NotNull
                @Pattern(
                        regexp = "^[A-Z0-9_-]{2,30}$",
                        message = "Prerequisite id must be like CS101 or CS_101"
                )String
                > studentIds,

        Set<
                @NotNull
                @Pattern(
                        regexp = "^[A-Z0-9_-]{2,30}$",
                        message = "Prerequisite id must be like CS101 or CS_101"
                )String
                > teacherIds,

        @NotBlank
        @Size
        String discipline,

        @NotNull
        Integer credits,

        @NotBlank
        @Size(min = 1, max = 150)
        String description



) {}
