package pl.aleksandrow.migawka.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.aleksandrow.migawka.exception.ResourceNotFoundException;
import pl.aleksandrow.migawka.model.Ticket;
import pl.aleksandrow.migawka.model.TransportOperator;
import pl.aleksandrow.migawka.repository.TicketRepository;
import pl.aleksandrow.migawka.repository.TransportOperatorRepository;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TicketServiceTest {
    @Mock
    private TicketRepository ticketRepository;

    @Mock
    private TransportOperatorRepository operatorRepository;

    @InjectMocks
    private TicketService ticketService;


    @Test
    void returnAllTickets() {
        Ticket ticket1 = new Ticket();
        Ticket ticket2 = new Ticket();
        List<Ticket> tickets = List.of(ticket1, ticket2);
        when(ticketRepository.findAll()).thenReturn(tickets);

        List<Ticket> result = ticketService.getAllTickets();
        assertThat(result).hasSize(2);
        assertThat(result).containsExactly(ticket1, ticket2);
        verify(ticketRepository).findAll();
    }

    @Test
    void returnTicketById() {
        Ticket ticket = new Ticket();
        when(ticketRepository.findById(1)).thenReturn(Optional.of(ticket));
        Ticket result = ticketService.getTicketById(1);
        assertThat(result).isSameAs(ticket);
        verify(ticketRepository).findById(1);
    }

    @Test
    void throwExceptionWhenTicketDoesNotExist() {
        when(ticketRepository.findById(1)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> ticketService.getTicketById(1)).isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Nie znaleziono biletu o ID: 1");
        verify(ticketRepository).findById(1);
    }

    @Test
    void createTicketForExistingOperator() {
        TransportOperator operator = new TransportOperator();
        Ticket ticket = new Ticket("Bilet miesięczny", null, "Strefa 1", null,30);
        when(operatorRepository.findById(1)).thenReturn(Optional.of(operator));
        when(ticketRepository.save(ticket)).thenReturn(ticket);

        Ticket result = ticketService.createTicket(ticket, 1);
        assertThat(result).isSameAs(ticket);
        assertThat(result.getOperator()).isSameAs(operator);
        verify(operatorRepository).findById(1);
        verify(ticketRepository).save(ticket);
    }

    @Test
    void throwExceptionWhenOperatorDoesNotExistDuringCreation() {
        Ticket ticket = new Ticket("Bilet miesięczny",null,"Strefa 1",null,30);
        when(operatorRepository.findById(1)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> ticketService.createTicket(ticket, 1))
                .isInstanceOf(ResourceNotFoundException.class).hasMessage("Nie znaleziono przewoźnika o ID: 1");
        verify(operatorRepository).findById(1);
        verifyNoInteractions(ticketRepository);
    }
}
