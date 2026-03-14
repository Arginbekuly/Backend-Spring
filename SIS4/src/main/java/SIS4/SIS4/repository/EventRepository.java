package SIS4.SIS4.repository;

import SIS4.SIS4.domain.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
