package pl.aleksandrow.migawka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.aleksandrow.migawka.model.Application;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {
}
