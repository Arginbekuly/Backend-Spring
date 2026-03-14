package SIS4.SIS4.dto.response;

public record EventResponseDto(
        Long id,
        String title,
        String email,
        Double price,
        String description
) {}
