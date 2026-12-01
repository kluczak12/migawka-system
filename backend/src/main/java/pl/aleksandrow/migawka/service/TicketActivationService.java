package pl.aleksandrow.migawka.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.aleksandrow.migawka.dto.TicketActivationRequest;
import pl.aleksandrow.migawka.dto.TicketActivationResponse;
import pl.aleksandrow.migawka.exception.ResourceConflictException;
import pl.aleksandrow.migawka.exception.ResourceNotFoundException;
import pl.aleksandrow.migawka.model.ApplicationItem;
import pl.aleksandrow.migawka.model.TicketActivation;
import pl.aleksandrow.migawka.model.TicketPrice;
import pl.aleksandrow.migawka.repository.ApplicationItemRepository;
import pl.aleksandrow.migawka.repository.TicketActivationRepository;
import pl.aleksandrow.migawka.repository.TicketPriceRepository;

import java.time.LocalDate;

@Service
public class TicketActivationService {
    private final TicketActivationRepository ticketActivationRepository;
    private final ApplicationItemRepository applicationItemRepository;
    private final TicketPriceRepository ticketPriceRepository;


    public TicketActivationService(TicketActivationRepository ticketActivationRepository, ApplicationItemRepository applicationItemRepository, TicketPriceRepository ticketPriceRepository) {
        this.ticketActivationRepository = ticketActivationRepository;
        this.applicationItemRepository = applicationItemRepository;
        this.ticketPriceRepository = ticketPriceRepository;
    }

    @Transactional
    public TicketActivationResponse createActivation(Integer itemId, TicketActivationRequest request) {
        ApplicationItem item = findItem(itemId);

        if (ticketActivationRepository.existsByApplicationItem_ApplicationItemId(itemId)) {
            throw new ResourceConflictException("Ta pozycja wniosku ma już przypisaną aktywację");
        }

        TicketPrice ticketPrice = findAndValidateTicketPrice(request.getTicketPriceId(), item);
        TicketActivation activation = new TicketActivation();

        activation.setApplicationItem(item);
        activation.setTicketPrice(ticketPrice);
        activation.setTransportCardId(request.getTransportCardId());
        activation.setActivationDate(LocalDate.now());
        activation.setValidFrom(request.getValidFrom());
        activation.setValidUntil(request.getValidUntil());

        item.setActivation(activation);
        TicketActivation savedActivation = ticketActivationRepository.save(activation);
        return toResponse(savedActivation);
    }

    @Transactional
    public TicketActivationResponse updateActivation(Integer itemId, TicketActivationRequest request) {
        TicketActivation activation = ticketActivationRepository.findByApplicationItem_ApplicationItemId(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Nie znaleziono aktywacji dla pozycji wniosku o ID: "
                + itemId));

        ApplicationItem item = activation.getApplicationItem();
        TicketPrice ticketPrice = findAndValidateTicketPrice(request.getTicketPriceId(), item);

        activation.setTicketPrice(ticketPrice);
        activation.setTransportCardId(request.getTransportCardId());
        activation.setActivationDate(LocalDate.now());
        activation.setValidFrom(request.getValidFrom());
        activation.setValidUntil(request.getValidUntil());

        TicketActivation savedActivation = ticketActivationRepository.save(activation);
        return toResponse(savedActivation);
    }

    @Transactional(readOnly = true)
    public TicketActivationResponse getActivation(Integer itemId) {
        TicketActivation activation = ticketActivationRepository.findByApplicationItem_ApplicationItemId(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Nie znaleziono aktywacji dla pozycji wniosku o ID: "
                + itemId));
        return toResponse(activation);
    }

    private ApplicationItem findItem(Integer itemId) {
        return applicationItemRepository.findById(itemId) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono pozycji wniosku o ID: " + itemId));
    }

    private TicketPrice findAndValidateTicketPrice(Integer ticketPriceId, ApplicationItem item) {
        TicketPrice ticketPrice = ticketPriceRepository.findById(ticketPriceId) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono ceny biletu o ID: " + ticketPriceId));

        if (!ticketPrice.getTicket().getTicketId().equals(item.getTicket().getTicketId())) {
            throw new ResourceConflictException("Wybrana cena nie dotyczy biletu przypisanego do tej pozycji wniosku");
        }

        return ticketPrice;
    }

    private TicketActivationResponse toResponse(TicketActivation activation) {
        return new TicketActivationResponse(
                activation.getTicketActivationId(),
                activation.getApplicationItem().getApplicationItemId(),
                activation.getTicketPrice().getTicket().getTicketId(),
                activation.getTicketPrice().getTicket().getName(),
                activation.getTicketPrice().getTicketPriceId(),
                activation.getTicketPrice().getPrice(),
                activation.getTransportCardId(),
                activation.getActivationDate(),
                activation.getValidFrom(),
                activation.getValidUntil()
        );
    }
}
