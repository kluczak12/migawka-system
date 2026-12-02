package pl.aleksandrow.migawka.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.aleksandrow.migawka.dto.ApplicationItemResponse;
import pl.aleksandrow.migawka.exception.ResourceConflictException;
import pl.aleksandrow.migawka.exception.ResourceNotFoundException;
import pl.aleksandrow.migawka.model.*;
import pl.aleksandrow.migawka.repository.ApplicationItemRepository;
import pl.aleksandrow.migawka.repository.ApplicationRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ApplicationItemServiceTest {
    @Mock
    private ApplicationItemRepository applicationItemRepository;

    @Mock
    private ApplicationRepository applicationRepository;

//    Tworzy rzeczywistą instancję serwisu i wstrzykuje do niej zdefiniowane wyżej mocki
    @InjectMocks
    private ApplicationItemService applicationItemService;

    private ApplicationItem item;


    @BeforeEach
    void setUp() {
        Ticket ticket = new Ticket();
        ticket.setTicketId(1);
        ticket.setName("Okresowy ulgowy bilet imienny na linię A3");

        item = new ApplicationItem(ticket);
        item.setApplicationItemId(1);
    }

    @Test
    void returnItemsByApplicationId() {
        when(applicationRepository.existsById(1)).thenReturn(true);
        when(applicationItemRepository.findAllByApplication_ApplicationId(1)).thenReturn(List.of(item));

        List<ApplicationItemResponse> result = applicationItemService.getItemsByApplicationId(1);
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTicketName()).isEqualTo("Okresowy ulgowy bilet imienny na linię A3");
        assertThat(result.get(0).getDecision()).isEqualTo("PENDING");
        assertThat(result.get(0).getWorkflowStatus()).isEqualTo("SUBMITTED");
    }

    @Test
    void throwExceptionWhenApplicationDoesNotExist() {
        when(applicationRepository.existsById(999)).thenReturn(false);
        assertThatThrownBy(() -> applicationItemService.getItemsByApplicationId(999)).isInstanceOf(ResourceNotFoundException.class);
        verify(applicationItemRepository, never()).findAllByApplication_ApplicationId(anyInt());
    }

    @Test
    void returnItemById() {
        when(applicationItemRepository.findById(1)).thenReturn(Optional.of(item));
        ApplicationItemResponse result = applicationItemService.getItemById(1);
        assertThat(result.getApplicationItemId()).isEqualTo(1);
        assertThat(result.getTicketName()).isEqualTo("Okresowy ulgowy bilet imienny na linię A3");
    }

    @Test
    void throwExceptionWhenItemDoesNotExist() {
        when(applicationItemRepository.findById(999)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> applicationItemService.getItemById(999)).isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void approveItemAndSetReadyForPickupStatus() {
        when(applicationItemRepository.findById(1)).thenReturn(Optional.of(item));
        when(applicationItemRepository.save(item)).thenReturn(item);

        ApplicationItemResponse result = applicationItemService.updateDecision(1, Decision.APPROVED);
        assertThat(item.getDecision()).isEqualTo(Decision.APPROVED);
        assertThat(item.getWorkflowStatus()).isEqualTo(WorkflowStatus.READY_FOR_PICKUP);
        assertThat(result.getDecision()).isEqualTo("APPROVED");
        verify(applicationItemRepository).save(item);
    }

    @Test
    void rejectItemAndClearActivationDates() {
        TicketActivation activation = new TicketActivation();
        activation.setValidFrom(LocalDate.of(2026, 12, 1));
        activation.setValidUntil(LocalDate.of(2027, 2, 28));
        item.setActivation(activation);

        when(applicationItemRepository.findById(1)).thenReturn(Optional.of(item));
        when(applicationItemRepository.save(item)).thenReturn(item);

        ApplicationItemResponse result = applicationItemService.updateDecision(1, Decision.REJECTED);
        assertThat(item.getDecision()).isEqualTo(Decision.REJECTED);
        assertThat(item.getWorkflowStatus()).isEqualTo(WorkflowStatus.REJECTED);
        assertThat(activation.getValidFrom()).isNull();
        assertThat(activation.getValidUntil()).isNull();
        assertThat(result.getDecision()).isEqualTo("REJECTED");
        verify(applicationItemRepository).save(item);
    }

    @Test
    void trySettingPendingDecisionManually() {
        when(applicationItemRepository.findById(1)).thenReturn(Optional.of(item));
        assertThatThrownBy(() ->
                applicationItemService.updateDecision(1, Decision.PENDING)).isInstanceOf(ResourceConflictException.class);
        verify(applicationItemRepository, never()).save(any());
    }

    @Test
    void movePendingItemToProcessing() {
        when(applicationItemRepository.findById(1)).thenReturn(Optional.of(item));
        when(applicationItemRepository.save(item)).thenReturn(item);

        ApplicationItemResponse result = applicationItemService.updateWorkflowStatus(1, WorkflowStatus.PROCESSING);
        assertThat(item.getDecision()).isEqualTo(Decision.PENDING);
        assertThat(item.getWorkflowStatus()).isEqualTo(WorkflowStatus.PROCESSING);
        assertThat(result.getWorkflowStatus()).isEqualTo("PROCESSING");
        verify(applicationItemRepository).save(item);
    }

    @Test
    void moveApprovedItemFromProcessingToReadyForPickup() {
        item.setDecision(Decision.APPROVED);
        item.setWorkflowStatus(WorkflowStatus.PROCESSING);

        when(applicationItemRepository.findById(1)).thenReturn(Optional.of(item));
        when(applicationItemRepository.save(item)).thenReturn(item);

        applicationItemService.updateWorkflowStatus(1, WorkflowStatus.READY_FOR_PICKUP);
        assertThat(item.getWorkflowStatus()).isEqualTo(WorkflowStatus.READY_FOR_PICKUP);
    }

    @Test
    void moveApprovedItemToCollected() {
        item.setDecision(Decision.APPROVED);
        item.setWorkflowStatus(WorkflowStatus.READY_FOR_PICKUP);

        when(applicationItemRepository.findById(1)).thenReturn(Optional.of(item));
        when(applicationItemRepository.save(item)).thenReturn(item);

        ApplicationItemResponse result = applicationItemService.updateWorkflowStatus(1, WorkflowStatus.COLLECTED);
        assertThat(result.getWorkflowStatus()).isEqualTo("COLLECTED");
        assertThat(item.getWorkflowStatus()).isEqualTo(WorkflowStatus.COLLECTED);
    }

    @Test
    void tryChangingStatusOfRejectedItem() {
        item.setDecision(Decision.REJECTED);
        item.setWorkflowStatus(WorkflowStatus.REJECTED);

        when(applicationItemRepository.findById(1)).thenReturn(Optional.of(item));
        assertThatThrownBy(() -> applicationItemService.updateWorkflowStatus(1, WorkflowStatus.PROCESSING))
                .isInstanceOf(ResourceConflictException.class);
        verify(applicationItemRepository, never()).save(any());
    }

    @Test
    void trySkippingWorkflowStages() {
        item.setDecision(Decision.APPROVED);
        item.setWorkflowStatus(WorkflowStatus.SUBMITTED);

        when(applicationItemRepository.findById(1)).thenReturn(Optional.of(item));
        assertThatThrownBy(() -> applicationItemService.updateWorkflowStatus(1, WorkflowStatus.COLLECTED))
                .isInstanceOf(ResourceConflictException.class);
        verify(applicationItemRepository, never()).save(any());
    }

    @Test
    void trySavingWhenStatusDoesNotChange() {
        item.setDecision(Decision.PENDING);
        item.setWorkflowStatus(WorkflowStatus.SUBMITTED);

        when(applicationItemRepository.findById(1)).thenReturn(Optional.of(item));
        applicationItemService.updateWorkflowStatus(1, WorkflowStatus.SUBMITTED);
        verify(applicationItemRepository, never()).save(any());
    }
}
