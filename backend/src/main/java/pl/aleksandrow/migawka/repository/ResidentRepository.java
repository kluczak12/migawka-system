package pl.aleksandrow.migawka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.aleksandrow.migawka.model.Resident;

import java.util.List;

public interface ResidentRepository extends JpaRepository<Resident, Integer> {
    List<Resident> findAllByArchivedFalse();


    boolean existsByPesel(String pesel);
}
