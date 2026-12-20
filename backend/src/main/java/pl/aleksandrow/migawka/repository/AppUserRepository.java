package pl.aleksandrow.migawka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.aleksandrow.migawka.model.AppUser;

import java.util.List;
import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Integer> {
    Optional<AppUser> findByUsername(String username);

    boolean existsByUsername(String username);

    List<AppUser> findAllByAchivedFalse();
}
