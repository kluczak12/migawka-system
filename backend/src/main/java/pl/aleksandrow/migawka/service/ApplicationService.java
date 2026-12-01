package pl.aleksandrow.migawka.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.aleksandrow.migawka.dto.ApplicationItemResponse;
import pl.aleksandrow.migawka.dto.ApplicationRequest;
import pl.aleksandrow.migawka.dto.ApplicationResponse;
import pl.aleksandrow.migawka.exception.ResourceConflictException;
import pl.aleksandrow.migawka.exception.ResourceNotFoundException;
import pl.aleksandrow.migawka.model.Application;
import pl.aleksandrow.migawka.model.ApplicationItem;
import pl.aleksandrow.migawka.model.Resident;
import pl.aleksandrow.migawka.model.Ticket;
import pl.aleksandrow.migawka.repository.ApplicationRepository;
import pl.aleksandrow.migawka.repository.ResidentRepository;
import pl.aleksandrow.migawka.repository.TicketRepository;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final ResidentRepository residentRepository;
    private final TicketRepository ticketRepository;


    public ApplicationService(ApplicationRepository applicationRepository, ResidentRepository residentRepository, TicketRepository ticketRepository) {
        this.applicationRepository = applicationRepository;
        this.residentRepository = residentRepository;
        this.ticketRepository = ticketRepository;
    }

//    utworzenie wniosku i wszystkich jego pozycji odbywa się w jednej transakcji
    @Transactional
    public ApplicationResponse createApplication(ApplicationRequest request) {
        Set<Integer> uniqueTicketsIds = new HashSet<>(request.getTicketIds());
        if (uniqueTicketsIds.size() != request.getTicketIds().size()) {
            throw new IllegalArgumentException("Lista biletów nie może zawierać powtórzonych ID");
        }

        Resident applicant = residentRepository.findById(request.getApplicantId()) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono wnioskodawcy o ID"));
        if (applicant.isArchived()) {
            throw new ResourceConflictException("Wnioskodawca jest zarchiwizowany");
        }

        Resident beneficiary = residentRepository.findById(request.getBeneficiaryId()) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono beneficjenta o ID: " + request.getBeneficiaryId()));
        if (beneficiary.isArchived()) {
            throw new ResourceConflictException("Beneficjent jest zarchiwizowany");
        }

        Application application = new Application(
                applicant,
                beneficiary,
                LocalDate.now(),
                request.getNotes()
        );

        for (Integer ticketId : request.getTicketIds()) {
            Ticket ticket = ticketRepository.findById(ticketId) .orElseThrow(() ->
                    new ResourceNotFoundException("Nie znaleziono biletu o ID: " + ticketId));

            ApplicationItem item  = new ApplicationItem(ticket);
            application.addItem(item);
        }

        Application savedApplication = applicationRepository.save(application);
        return toResponse(savedApplication);
    }

    @Transactional(readOnly = true)
    public List<ApplicationResponse> getAllApplications() {
        return applicationRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional
    public ApplicationResponse getApplicationById(Integer id) {
        Application application = applicationRepository.findById(id) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono wniosku o ID: " + id));
        return toResponse(application);
    }

    private ApplicationResponse toResponse(Application application) {
        List<ApplicationItemResponse> itemResponses = application.getItems().stream().map(item -> new ApplicationItemResponse(
                item.getApplicationItemId(),
                item.getTicket().getTicketId(),
                item.getTicket().getName(),
                item.getDecision().name(),
                item.getWorkflowStatus().name()
        )).toList();

        return new ApplicationResponse(
                application.getApplicationId(),
                application.getApplicant().getResidentId(),
                application.getApplicant().getFirstName() + " " + application.getApplicant().getLastName(),
                application.getBeneficiary().getResidentId(),
                application.getBeneficiary().getFirstName() + " " + application.getBeneficiary().getLastName(),
                application.getReceivedDate(),
                itemResponses,
                application.getNotes()
        );
    }
}
