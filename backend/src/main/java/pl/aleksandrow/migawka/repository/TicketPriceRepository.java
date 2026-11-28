package pl.aleksandrow.migawka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.aleksandrow.migawka.model.TicketPrice;

import java.time.LocalDate;

public interface TicketPriceRepository extends JpaRepository<TicketPrice, Integer> {
//    Sprawdzenie, czy dla wskazanego biletu istnieje już cena, której okres obowiązywania przecina się z nowym okresem
//    :zmienna - miejsce, w które Spring wstawi wartość przekazaną do metody
//    zapytanie natywne jest gotowym zapytaniem SQL do bazy
    @Query(value = """
                SELECT EXISTS (
                    SELECT 1
                    FROM ticket_price tp
                    WHERE tp.ticket_id = :ticketId
                        AND (CAST(:validUntil AS DATE) IS NULL OR tp.valid_from <= CAST(:validUntil AS DATE))
                        AND (tp.valid_until IS NULL OR tp.valid_until >= CAST(:validFrom AS DATE))
                )
        """, nativeQuery = true)
    boolean existsOverlappingPeriod(@Param("ticketId") Integer ticketId, @Param("validFrom")LocalDate validFrom,
                                    @Param("validUntil") LocalDate validUntil);
}
