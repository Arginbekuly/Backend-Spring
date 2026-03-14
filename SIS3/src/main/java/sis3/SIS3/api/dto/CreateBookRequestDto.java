package sis3.SIS3.api.dto;


public record CreateBookRequestDto(
        String title,
        String author,
        String year
    ) {}
