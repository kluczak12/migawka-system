package pl.aleksandrow.migawka.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pl.aleksandrow.migawka.dto.TicketPriceRequest;
import pl.aleksandrow.migawka.dto.TicketPriceResponse;
import pl.aleksandrow.migawka.model.TicketPrice;
import pl.aleksandrow.migawka.service.TicketPriceService;

import java.util.List;

@RestController
@RequestMapping("/api/ticket-prices")
public class TicketPriceController {
    private final TicketPriceService ticketPriceService;


    public TicketPriceController(TicketPriceService ticketPriceService) {
        this.ticketPriceService = ticketPriceService;
    }

    @GetMapping
    public List<TicketPriceResponse> getAllPrices() {
        return ticketPriceService.getAllPrices().stream().map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    public TicketPriceResponse getPriceById(@PathVariable Integer id) {
        return toResponse(ticketPriceService.getPriceById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TicketPriceResponse createPrice(@Valid @RequestBody TicketPriceRequest request) {
        TicketPrice price = new TicketPrice(
                null,
                request.getPrice(),
                request.getValidFrom(),
                request.getValidUntil()
        );

        TicketPrice savedPrice = ticketPriceService.createPrice(
                price,
                request.getTicketId()
        );

        return toResponse(savedPrice);
    }

    private TicketPriceResponse toResponse(TicketPrice price) {
        return new TicketPriceResponse(
                price.getTicketPriceId(),
                price.getTicket().getTicketId(),
                price.getTicket().getName(),
                price.getPrice(),
                price.getValidFrom(),
                price.getValidUntil()
        );
    }
}
