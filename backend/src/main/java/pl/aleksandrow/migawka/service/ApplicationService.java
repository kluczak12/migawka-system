package pl.aleksandrow.migawka.service;

import org.springframework.stereotype.Service;
import pl.aleksandrow.migawka.dto.ApplicationRequest;
import pl.aleksandrow.migawka.exception.ResourceConflictException;
import pl.aleksandrow.migawka.exception.ResourceNotFoundException;
import pl.aleksandrow.migawka.model.Application;
import pl.aleksandrow.migawka.model.Resident;
import pl.aleksandrow.migawka.model.Ticket;
import pl.aleksandrow.migawka.repository.ApplicationRepository;
import pl.aleksandrow.migawka.repository.ResidentRepository;
import pl.aleksandrow.migawka.repository.TicketRepository;

import java.time.LocalDate;
import java.util.List;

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

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public Application getApplicationById(Integer id) {
        return applicationRepository.findById(id) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono wniosku o ID: " + id));
    }

    public Application createApplication(ApplicationRequest request) {
        Resident applicant = residentRepository.findById(request.getApplicantId()) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono wnioskodawcy o ID: " + request.getApplicantId()));

        Resident beneficiary = residentRepository.findById(request.getBeneficiaryId()) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono beneficjenta o ID: " + request.getBeneficiaryId()));

        if (applicant.isArchived()) {
            throw new ResourceConflictException("Wnioskodawca jest zarchiwizowany");
        }
        if (beneficiary.isArchived()) {
            throw new ResourceConflictException("Beneficjent jest zarchiwizowany");
        }

        Ticket ticket = ticketRepository.findById(request.getTicketId()) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono bieltu o ID: " + request.getTicketId()));

        LocalDate receivedDate = LocalDate.now();
        Application application = new Application(
                applicant,
                beneficiary,
                ticket,
                request.getRegisterNumber(),
                receivedDate
        );

        return applicationRepository.save(application);
    }
}
