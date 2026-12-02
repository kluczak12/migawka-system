package pl.aleksandrow.migawka.service;

import org.springframework.stereotype.Service;
import pl.aleksandrow.migawka.exception.ResourceNotFoundException;
import pl.aleksandrow.migawka.model.Ticket;
import pl.aleksandrow.migawka.model.TransportOperator;
import pl.aleksandrow.migawka.repository.TicketRepository;
import pl.aleksandrow.migawka.repository.TransportOperatorRepository;

import java.util.List;

@Service
public class TicketService {
    private final TicketRepository ticketRepository;
    private final TransportOperatorRepository operatorRepository;


    public TicketService(TicketRepository ticketRepository, TransportOperatorRepository operatorRepository) {
        this.ticketRepository = ticketRepository;
        this.operatorRepository = operatorRepository;
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public Ticket getTicketById(Integer id) {
        return ticketRepository.findById(id) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono biletu o ID: " + id));
    }

    public Ticket createTicket(Ticket ticket, Integer operatorId) {
        TransportOperator operator = operatorRepository.findById(operatorId) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono przewoźnika o ID: " + operatorId));
        ticket.setOperator(operator);
        return ticketRepository.save(ticket);
    }
}
