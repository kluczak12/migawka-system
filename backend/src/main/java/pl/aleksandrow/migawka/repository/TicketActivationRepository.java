package pl.aleksandrow.migawka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.aleksandrow.migawka.model.TicketActivation;

public interface TicketActivationRepository extends JpaRepository<TicketActivation, Integer> {
}
