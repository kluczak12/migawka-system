package pl.aleksandrow.migawka.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pl.aleksandrow.migawka.dto.TicketActivationRequest;
import pl.aleksandrow.migawka.dto.TicketActivationResponse;
import pl.aleksandrow.migawka.service.TicketActivationService;

@RestController
@RequestMapping("/api/application-items/{itemId}/activation")
public class TicketActivationController {
    private final TicketActivationService ticketActivationService;


    public TicketActivationController(TicketActivationService ticketActivationService) {
        this.ticketActivationService = ticketActivationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TicketActivationResponse createdActivation(@PathVariable Integer itemId,
                                                         @Valid @RequestBody TicketActivationRequest request) {
        return ticketActivationService.createActivation(itemId, request);
    }

    @PutMapping
    public TicketActivationResponse updateActivation(@PathVariable Integer itemId,
                                                     @Valid @RequestBody TicketActivationRequest request) {
        return ticketActivationService.updateActivation(itemId, request);
    }

    @GetMapping
    public TicketActivationResponse getActivation(@PathVariable Integer itemId) {
        return ticketActivationService.getActivation(itemId);
    }
}
