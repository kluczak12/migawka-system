package pl.aleksandrow.migawka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.aleksandrow.migawka.model.ApplicationItem;

public interface ApplicationItemRepository extends JpaRepository<ApplicationItem, Integer> {
}
