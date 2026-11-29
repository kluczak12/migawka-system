package pl.aleksandrow.migawka.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pl.aleksandrow.migawka.dto.TicketRequest;
import pl.aleksandrow.migawka.dto.TicketResponse;
import pl.aleksandrow.migawka.model.Ticket;
import pl.aleksandrow.migawka.service.TicketService;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    private final TicketService ticketService;


    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public List<TicketResponse> getAllTickets() {
        return ticketService.getAllTickets().stream().map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    public TicketResponse getTicketById(@PathVariable Integer id) {
        return toResponse(ticketService.getTicketById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TicketResponse createTicket(@Valid @RequestBody TicketRequest request) {
        String zone = request.getZone() == null || request.getZone().isBlank() ? null : request.getZone();
        String lineName = request.getLineName() == null || request.getLineName().isBlank()
                ? null : request.getLineName();

        Ticket ticket = new Ticket(
                request.getName(),
                null,
                zone,
                lineName,
                request.getDurationDays()
        );

        Ticket savedTicket = ticketService.createTicket(
                ticket,
                request.getOperatorId()
        );

        return toResponse(savedTicket);
    }

    private TicketResponse toResponse(Ticket ticket) {
        return new TicketResponse(
                ticket.getTicketId(),
                ticket.getName(),
                ticket.getOperator().getOperatorId(),
                ticket.getOperator().getName(),
                ticket.getZone(),
                ticket.getLineName(),
                ticket.getDurationDays()
        );
    }
}
