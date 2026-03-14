package sis3.SIS3.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.*;

import java.util.UUID;

@Data
@Entity
@Table(name = "books")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @Column(name = "title")
    String title;

    @Column(name = "author")
    String author;

    @Column(name = "year")
    String year;

}
