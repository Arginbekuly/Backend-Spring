package SIS4.SIS4.domain;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "events")
public class Event{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "title", nullable = false)
    String title;

    @Column(name = "email", unique = true,  nullable = false)
    String email;

    @Column(name = "price", nullable = false)
    Double price;

    @Column(name = "description")
    String description;
}
