package pl.aleksandrow.migawka.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pl.aleksandrow.migawka.dto.ApplicationRequest;
import pl.aleksandrow.migawka.dto.ApplicationResponse;
import pl.aleksandrow.migawka.model.Application;
import pl.aleksandrow.migawka.service.ApplicationService;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    private final ApplicationService applicationService;


    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping
    public List<ApplicationResponse> getAllApplications() {
        return applicationService.getAllApplications().stream().map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    public ApplicationResponse getApplicationById(@PathVariable Integer id) {
        return toResponse(applicationService.getApplicationById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApplicationResponse createApplication(@Valid @RequestBody ApplicationRequest request) {
        Application application = applicationService.createApplication(request);
        return toResponse(application);
    }

    private ApplicationResponse toResponse(Application application) {
        return new ApplicationResponse(
                application.getApplicationId(),
                application.getApplicant().getResidentId(),
                application.getApplicant().getFirstName() + " " + application.getApplicant().getLastName(),
                application.getBeneficiary().getResidentId(),
                application.getBeneficiary().getFirstName() + " " + application.getBeneficiary().getLastName(),
                application.getTicket().getTicketId(),
                application.getTicket().getName(),
                application.getRegisterNumber(),
                application.getReceivedDate(),
                application.getCalendarYear(),
                application.getHalfYear(),
                application.getDecision(),
                application.getWorkflowStatus()
        );
    }
}
