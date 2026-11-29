package pl.aleksandrow.migawka.service;

import org.springframework.stereotype.Service;
import pl.aleksandrow.migawka.exception.ResourceConflictException;
import pl.aleksandrow.migawka.exception.ResourceNotFoundException;
import pl.aleksandrow.migawka.model.Ticket;
import pl.aleksandrow.migawka.model.TicketPrice;
import pl.aleksandrow.migawka.repository.TicketPriceRepository;
import pl.aleksandrow.migawka.repository.TicketRepository;

import java.util.List;

@Service
public class TicketPriceService {
    private final TicketPriceRepository ticketPriceRepository;
    private final TicketRepository ticketRepository;


    public TicketPriceService(TicketPriceRepository ticketPriceRepository, TicketRepository ticketRepository) {
        this.ticketPriceRepository = ticketPriceRepository;
        this.ticketRepository = ticketRepository;
    }

    public List<TicketPrice> getAllPrices() {
        return ticketPriceRepository.findAll();
    }

    public TicketPrice getPriceById(Integer id) {
        return ticketPriceRepository.findById(id) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono ceny o ID: " + id));
    }

    public TicketPrice createPrice(TicketPrice price, Integer ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono biletu o ID: " + ticketId));

        boolean overlapping = ticketPriceRepository.existsOverlappingPeriod(
                ticketId,
                price.getValidFrom(),
                price.getValidUntil()
        );

        if (overlapping) {
            throw new ResourceConflictException("W podanym okresie dla tego biletu obowiązuje już inna cena");
        }

        price.setTicket(ticket);
        return ticketPriceRepository.save(price);
    }
}
