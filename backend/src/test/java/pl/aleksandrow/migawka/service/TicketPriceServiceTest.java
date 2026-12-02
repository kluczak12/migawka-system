package pl.aleksandrow.migawka.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.aleksandrow.migawka.exception.ResourceConflictException;
import pl.aleksandrow.migawka.exception.ResourceNotFoundException;
import pl.aleksandrow.migawka.model.Ticket;
import pl.aleksandrow.migawka.model.TicketPrice;
import pl.aleksandrow.migawka.repository.TicketPriceRepository;
import pl.aleksandrow.migawka.repository.TicketRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TicketPriceServiceTest {
    @Mock
    private TicketPriceRepository ticketPriceRepository;

    @Mock
    private TicketRepository ticketRepository;

    @InjectMocks
    private TicketPriceService ticketPriceService;


    @Test
    void returnAllPrices() {
        TicketPrice price1 = new TicketPrice();
        TicketPrice price2 = new TicketPrice();
        List<TicketPrice> prices = List.of(price1, price2);
        when(ticketPriceRepository.findAll()).thenReturn(prices);

        List<TicketPrice> result = ticketPriceService.getAllPrices();
        assertThat(result).hasSize(2);
        assertThat(result).containsExactly(price1, price2);
        verify(ticketPriceRepository).findAll();
    }

    @Test
    void returnPriceById() {
        TicketPrice price = new TicketPrice();
        when(ticketPriceRepository.findById(5)).thenReturn(Optional.of(price));
        TicketPrice result = ticketPriceService.getPriceById(5);
        assertThat(result).isSameAs(price);
        verify(ticketPriceRepository).findById(5);
    }

    @Test
    void throwExceptionWhenPriceDoesNotExist() {
        when(ticketPriceRepository.findById(5)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> ticketPriceService.getPriceById(5)).isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Nie znaleziono ceny o ID: 5");
        verify(ticketPriceRepository).findById(5);
    }

    @Test
    void createPriceForExistingTicketWithoutOverlappingPeriod() {
        Ticket ticket = new Ticket();
        LocalDate validFrom = LocalDate.of(2026, 1, 1);
        LocalDate validUntil = LocalDate.of(2026, 12, 31);
        TicketPrice price = new TicketPrice(null, new BigDecimal("50.00"), validFrom, validUntil);

        when(ticketRepository.findById(1)).thenReturn(Optional.of(ticket));
        when(ticketPriceRepository.existsOverlappingPeriod(1, validFrom, validUntil)).thenReturn(false);
        when(ticketPriceRepository.save(price)).thenReturn(price);

        TicketPrice result = ticketPriceService.createPrice(price, 1);
        assertThat(result).isSameAs(price);
        assertThat(result.getTicket()).isSameAs(ticket);
        assertThat(result.getPrice()).isEqualByComparingTo("50.00");
        verify(ticketRepository).findById(1);
        verify(ticketPriceRepository).existsOverlappingPeriod(1, validFrom, validUntil);
        verify(ticketPriceRepository).save(price);
    }

    @Test
    void throwExceptionWhenTicketDoesNotExistDuringCreation() {
        TicketPrice price = new TicketPrice(
                null,
                new BigDecimal("50.00"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 12, 31)
        );

        when(ticketRepository.findById(1)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> ticketPriceService.createPrice(price, 1))
                .isInstanceOf(ResourceNotFoundException.class).hasMessage("Nie znaleziono biletu o ID: 1");
        verify(ticketRepository).findById(1);
        verifyNoInteractions(ticketPriceRepository);
    }

    @Test
    void rejectPriceWhenPeriodOverlapsWithExistingPrice() {
        Ticket ticket = new Ticket();
        LocalDate validFrom = LocalDate.of(2026, 1, 1);
        LocalDate validUntil = LocalDate.of(2026, 12, 31);
        TicketPrice price = new TicketPrice(null, new BigDecimal("50.00"), validFrom, validUntil);

        when(ticketRepository.findById(1)).thenReturn(Optional.of(ticket));
        when(ticketPriceRepository.existsOverlappingPeriod(1, validFrom, validUntil)).thenReturn(true);

        assertThatThrownBy(() -> ticketPriceService.createPrice(price, 1))
                .isInstanceOf(ResourceConflictException.class)
                .hasMessage("W podanym okresie dla tego biletu obowiązuje już inna cena");
        verify(ticketRepository).findById(1);
        verify(ticketPriceRepository).existsOverlappingPeriod(1, validFrom, validUntil);
        verify(ticketPriceRepository, never()).save(any());
    }

    @Test
    void allowPriceWithoutEndDateWhenPeriodDoesNotOverlap() {
        Ticket ticket = new Ticket();
        LocalDate validFrom = LocalDate.of(2026, 1, 1);
        TicketPrice price = new TicketPrice(null, new BigDecimal("60.00"), validFrom, null);

        when(ticketRepository.findById(1)).thenReturn(Optional.of(ticket));
        when(ticketPriceRepository.existsOverlappingPeriod(1, validFrom, null)).thenReturn(false);
        when(ticketPriceRepository.save(price)).thenReturn(price);

        TicketPrice result = ticketPriceService.createPrice(price, 1);
        assertThat(result).isSameAs(price);
        assertThat(result.getTicket()).isSameAs(ticket);
        assertThat(result.getValidUntil()).isNull();
        verify(ticketPriceRepository).existsOverlappingPeriod(1, validFrom, null);
        verify(ticketPriceRepository).save(price);
    }
}
