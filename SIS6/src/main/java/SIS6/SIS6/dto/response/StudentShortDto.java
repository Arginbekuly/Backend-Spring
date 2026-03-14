package SIS6.SIS6.dto.response;

public record StudentShortDto(
        String id,
        String name,
        String surname,
        String email,
        Integer yearOfStudy
) {
}
