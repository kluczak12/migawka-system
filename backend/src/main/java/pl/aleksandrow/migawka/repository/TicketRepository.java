package pl.aleksandrow.migawka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.aleksandrow.migawka.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Integer> {
}
