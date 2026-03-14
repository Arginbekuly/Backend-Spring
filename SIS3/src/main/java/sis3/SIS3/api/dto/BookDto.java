package sis3.SIS3.api.dto;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;
@Builder
public record BookDto (
    UUID id,
    String title,
    String author,
    String year
    ){}
