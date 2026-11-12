package pl.aleksandrow.migawka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.aleksandrow.migawka.model.Resident;

import java.util.List;

public interface ResidentRepository extends JpaRepository<Resident, Integer> {
//    Spring Data JPA sam rozpozna metodę???
    List<Resident> findAllByArchivedFalse();
}
