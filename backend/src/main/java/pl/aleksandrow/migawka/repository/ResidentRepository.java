package pl.aleksandrow.migawka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.aleksandrow.migawka.model.Resident;

public interface ResidentRepository extends JpaRepository<Resident, Integer> {
}
