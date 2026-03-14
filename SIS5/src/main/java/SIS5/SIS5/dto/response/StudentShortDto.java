package SIS5.SIS5.dto.response;

public record StudentShortDto(
        String id,
        String name,
        String surname,
        String email,
        Integer yearOfStudy
) {
}
