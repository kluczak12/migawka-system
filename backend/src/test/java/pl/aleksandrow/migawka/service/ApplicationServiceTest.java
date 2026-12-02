package pl.aleksandrow.migawka.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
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
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ApplicationServiceTest {
    @Mock
    private ApplicationRepository applicationRepository;

    @Mock
    private ResidentRepository residentRepository;

    @Mock
    private TicketRepository ticketRepository;

    @InjectMocks
    private ApplicationService applicationService;

    private Resident applicant;
    private Resident beneficiary;
    private Ticket ticket1;
    private Ticket ticket2;


    @BeforeEach
    void setUp() {
        applicant = new Resident();
        applicant.setResidentId(1);
        applicant.setFirstName("Jan");
        applicant.setLastName("Kowalski");
        applicant.setArchived(false);

        beneficiary = new Resident();
        beneficiary.setResidentId(2);
        beneficiary.setFirstName("Anna");
        beneficiary.setLastName("Kowalska");
        beneficiary.setArchived(false);

        ticket1 = new Ticket();
        ticket1.setTicketId(1);
        ticket1.setName("Bilet miesięczny");

        ticket2 = new Ticket();
        ticket2.setTicketId(2);
        ticket2.setName("Bilet kwartalny");
    }

    private ApplicationRequest createRequest(List<Integer> ticketIds) {
        ApplicationRequest request = new ApplicationRequest();
        request.setApplicantId(1);
        request.setBeneficiaryId(2);
        request.setTicketIds(ticketIds);
        request.setNotes("Uwagi testowe");
        return request;
    }

    private void mockResidents() {
        when(residentRepository.findById(1)).thenReturn(Optional.of(applicant));
        when(residentRepository.findById(2)).thenReturn(Optional.of(beneficiary));
    }

    @Test
    void createApplicationWithOneTicket() {
        mockResidents();
        when(ticketRepository.findById(1)).thenReturn(Optional.of(ticket1));
        when(applicationRepository.save(any(Application.class))).thenAnswer(invocation -> {
                    Application application = invocation.getArgument(0);
                    application.setApplicationId(10);
                    application.getItems().get(0).setApplicationItemId(100);
                    return application;
                });

        ApplicationResponse result = applicationService.createApplication(createRequest(List.of(1)));
        assertThat(result.getApplicationId()).isEqualTo(10);
        assertThat(result.getApplicantName()).isEqualTo("Jan Kowalski");
        assertThat(result.getBeneficiaryName()).isEqualTo("Anna Kowalska");
        assertThat(result.getNotes()).isEqualTo("Uwagi testowe");
        assertThat(result.getItems()).hasSize(1);
        assertThat(result.getItems().get(0).getTicketName()).isEqualTo("Bilet miesięczny");
        assertThat(result.getItems().get(0).getDecision()).isEqualTo("PENDING");
        assertThat(result.getItems().get(0).getWorkflowStatus()).isEqualTo("SUBMITTED");
        verify(applicationRepository).save(any(Application.class));
    }

    @Test
    void createApplicationWithMultipleTickets() {
        mockResidents();
        when(ticketRepository.findById(1)).thenReturn(Optional.of(ticket1));
        when(ticketRepository.findById(2)).thenReturn(Optional.of(ticket2));
        when(applicationRepository.save(any(Application.class))).thenAnswer(invocation ->
                invocation.getArgument(0));

        ApplicationResponse result = applicationService.createApplication(createRequest(List.of(1, 2)));
        assertThat(result.getItems()).hasSize(2);
        assertThat(result.getItems()).extracting("ticketName")
                .containsExactly("Bilet miesięczny", "Bilet kwartalny");
        assertThat(result.getItems()).extracting("decision").containsOnly("PENDING");
        assertThat(result.getItems()).extracting("workflowStatus").containsOnly("SUBMITTED");
    }

    @Test
    void setReceivedDateWhenCreatingApplication() {
        mockResidents();
        when(ticketRepository.findById(1)).thenReturn(Optional.of(ticket1));
        when(applicationRepository.save(any(Application.class))).thenAnswer(invocation ->
                invocation.getArgument(0));

        ApplicationResponse result = applicationService.createApplication(createRequest(List.of(1)));
        assertThat(result.getReceivedDate()).isEqualTo(LocalDate.now());
    }

    @Test
    void rejectDuplicateTicketIds() {
        assertThatThrownBy(() -> applicationService.createApplication(createRequest(List.of(1, 1))))
                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("powtórzonych ID");
        verifyNoInteractions(residentRepository, ticketRepository, applicationRepository);
    }

    @Test
    void throwExceptionWhenApplicantDoesNotExist() {
        when(residentRepository.findById(1)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> applicationService.createApplication(createRequest(List.of(1))))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(applicationRepository, never()).save(any());
    }

    @Test
    void rejectArchivedApplicant() {
        applicant.setArchived(true);
        when(residentRepository.findById(1)).thenReturn(Optional.of(applicant));
        assertThatThrownBy(() -> applicationService.createApplication(createRequest(List.of(1))))
                .isInstanceOf(ResourceConflictException.class);
        verify(applicationRepository, never()).save(any());
    }

    @Test
    void trowExceptionWhenBeneficiaryDoesNotExist() {
        when(residentRepository.findById(1)).thenReturn(Optional.of(applicant));
        when(residentRepository.findById(2)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> applicationService.createApplication(createRequest(List.of(1))))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(applicationRepository, never()).save(any());
    }

    @Test
    void rejectArchivedBeneficiary() {
        beneficiary.setArchived(true);
        mockResidents();

        assertThatThrownBy(() -> applicationService.createApplication(createRequest(List.of(1))))
                .isInstanceOf(ResourceConflictException.class);
        verify(ticketRepository, never()).findById(any());
        verify(applicationRepository, never()).save(any());
    }

    @Test
    void throwExceptionWhenTicketDoesNotExist() {
        mockResidents();
        when(ticketRepository.findById(999)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> applicationService.createApplication(createRequest(List.of(999))))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(applicationRepository, never()).save(any());
    }

    @Test
    void returnAllApplications() {
        Application application = createExistingApplication();
        when(applicationRepository.findAll()).thenReturn(List.of(application));
        List<ApplicationResponse> result = applicationService.getAllApplications();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getApplicantName()).isEqualTo("Jan Kowalski");
        assertThat(result.get(0).getItems()).hasSize(1);
    }

    @Test
    void returnApplicationById() {
        Application application = createExistingApplication();
        application.setApplicationId(10);
        when(applicationRepository.findById(10)).thenReturn(Optional.of(application));

        ApplicationResponse result = applicationService.getApplicationById(10);
        assertThat(result.getApplicationId()).isEqualTo(10);
        assertThat(result.getApplicantName()).isEqualTo("Jan Kowalski");
        assertThat(result.getBeneficiaryName()).isEqualTo("Anna Kowalska");
    }

    @Test
    void shrowExceptionWhenApplicationDoesNotExist() {
        when(applicationRepository.findById(999)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> applicationService.getApplicationById(999)).isInstanceOf(ResourceNotFoundException.class);
    }

    private Application createExistingApplication() {
        Application application = new Application(
                applicant,
                beneficiary,
                LocalDate.of(2026, 12, 1),
                "Uwagi testowe"
        );
        application.setApplicationId(10);

        ApplicationItem item = new ApplicationItem(ticket1);
        item.setApplicationItemId(100);
        application.addItem(item);
        return application;
    }
}
