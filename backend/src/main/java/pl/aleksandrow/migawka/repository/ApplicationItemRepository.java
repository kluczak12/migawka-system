package pl.aleksandrow.migawka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.aleksandrow.migawka.model.ApplicationItem;

import java.util.List;

public interface ApplicationItemRepository extends JpaRepository<ApplicationItem, Integer> {
//    "_" w nazwie oznacza zejście do właściwości application w ApplicationItem
    List<ApplicationItem> findAllByApplication_ApplicationId(Integer applicationId);
}
