package pl.aleksandrow.migawka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.aleksandrow.migawka.model.TransportOperator;

public interface TransportOperatorRepository extends JpaRepository<TransportOperator, Integer> {
}
