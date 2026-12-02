package pl.aleksandrow.migawka.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.aleksandrow.migawka.dto.ApplicationItemResponse;
import pl.aleksandrow.migawka.dto.ApplicationResponse;
import pl.aleksandrow.migawka.exception.ResourceConflictException;
import pl.aleksandrow.migawka.exception.ResourceNotFoundException;
import pl.aleksandrow.migawka.model.ApplicationItem;
import pl.aleksandrow.migawka.model.Decision;
import pl.aleksandrow.migawka.model.TicketActivation;
import pl.aleksandrow.migawka.model.WorkflowStatus;
import pl.aleksandrow.migawka.repository.ApplicationItemRepository;
import pl.aleksandrow.migawka.repository.ApplicationRepository;

import java.util.List;

@Service
public class ApplicationItemService {
    private final ApplicationItemRepository applicationItemRepository;
    private final ApplicationRepository applicationRepository;


    public ApplicationItemService(ApplicationItemRepository applicationItemRepository, ApplicationRepository applicationRepository) {
        this.applicationItemRepository = applicationItemRepository;
        this.applicationRepository = applicationRepository;
    }

    @Transactional(readOnly = true)
    public List<ApplicationItemResponse> getItemsByApplicationId(Integer id) {
        if (!applicationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Nie znaleziono wniosku o ID: " + id);
        }

        return applicationItemRepository
                .findAllByApplication_ApplicationId(id)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ApplicationItemResponse getItemById(Integer itemId) {
        ApplicationItem item = findItem(itemId);
        return toResponse(item);
    }

    @Transactional
    public ApplicationItemResponse updateDecision(Integer itemId, Decision newDecision) {
        ApplicationItem item = findItem(itemId);

        if (newDecision == Decision.PENDING) {
            throw new ResourceConflictException("Nie można ręcznie ustawić decyzji PENDING");
        }
        if (newDecision == Decision.REJECTED) {
            item.setDecision(Decision.REJECTED);
            item.setWorkflowStatus(WorkflowStatus.REJECTED);

            TicketActivation activation = item.getActivation();
            if (activation != null) {
                activation.setValidFrom(null);
                activation.setValidUntil(null);
            }
        } else if (newDecision == Decision.APPROVED) {
            item.setWorkflowStatus(WorkflowStatus.READY_FOR_PICKUP);
            item.setDecision(Decision.APPROVED);
        }

        ApplicationItem savedItem = applicationItemRepository.save(item);
        return toResponse(savedItem);
    }

    @Transactional
    public ApplicationItemResponse updateWorkflowStatus(Integer itemId, WorkflowStatus newStatus) {
        ApplicationItem item = findItem(itemId);
        WorkflowStatus currentStatus = item.getWorkflowStatus();
        Decision currentDecision = item.getDecision();
        if (currentStatus == newStatus) {
            return toResponse(item);
        }

        boolean validTransition = false;
        if (currentStatus == WorkflowStatus.SUBMITTED && newStatus == WorkflowStatus.PROCESSING
                && currentDecision == Decision.PENDING) {
            validTransition = true;
        }

        if (currentDecision == Decision.APPROVED) {
            validTransition = (currentStatus == WorkflowStatus.SUBMITTED && newStatus == WorkflowStatus.PROCESSING)
                    || (currentStatus == WorkflowStatus.PROCESSING && newStatus == WorkflowStatus.READY_FOR_PICKUP)
                    || (currentStatus == WorkflowStatus.SUBMITTED && newStatus == WorkflowStatus.READY_FOR_PICKUP)
                    || (currentStatus == WorkflowStatus.READY_FOR_PICKUP && newStatus == WorkflowStatus.COLLECTED);
        }

        if (!validTransition) {
            throw new ResourceConflictException("Niedozwolona zmiana statusu z " + currentStatus + " na " + newStatus);
        }

        item.setWorkflowStatus(newStatus);
        ApplicationItem savedItem = applicationItemRepository.save(item);
        return toResponse(savedItem);
    }

    private ApplicationItem findItem(Integer itemId) {
        return applicationItemRepository.findById(itemId) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono pozycji wniosku o ID: " + itemId));
    }

    private ApplicationItemResponse toResponse(ApplicationItem item) {
        return new ApplicationItemResponse(
                item.getApplicationItemId(),
                item.getTicket().getTicketId(),
                item.getTicket().getName(),
                item.getDecision().name(),
                item.getWorkflowStatus().name()
        );
    }
}
