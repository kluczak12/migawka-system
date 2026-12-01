package pl.aleksandrow.migawka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.aleksandrow.migawka.model.TicketActivation;

import java.util.Optional;

public interface TicketActivationRepository extends JpaRepository<TicketActivation, Integer> {
    Optional<TicketActivation> findByApplicationItem_ApplicationItemId(Integer applicationItemId);

    boolean existsByApplicationItem_ApplicationItemId(Integer applicationItemId);
}
