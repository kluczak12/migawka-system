package pl.aleksandrow.migawka.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.aleksandrow.migawka.dto.ApplicationItemDecisionRequest;
import pl.aleksandrow.migawka.dto.ApplicationItemResponse;
import pl.aleksandrow.migawka.dto.ApplicationItemWorkflowStatusRequest;
import pl.aleksandrow.migawka.service.ApplicationItemService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApplicationItemController {
    private final ApplicationItemService applicationItemService;


    public ApplicationItemController(ApplicationItemService applicationItemService) {
        this.applicationItemService = applicationItemService;
    }

    @GetMapping("/applications/{applicationId}/items")
    public ResponseEntity<List<ApplicationItemResponse>> getItemsByApplicationId(@PathVariable Integer applicationId) {
        return ResponseEntity.ok(applicationItemService.getItemsByApplicationId(applicationId));
    }

    @GetMapping("/application-items/{id}")
    public ResponseEntity<ApplicationItemResponse> getItemById (@PathVariable Integer id) {
        return ResponseEntity.ok(applicationItemService.getItemById(id));
    }

    @PatchMapping("/application-items/{id}/decision")
    public ResponseEntity<ApplicationItemResponse> updateDecision(@PathVariable Integer id, @Valid @RequestBody
                                                                    ApplicationItemDecisionRequest request) {
        return ResponseEntity.ok(applicationItemService.updateDecision(id, request.getDecision()));
    }

    @PatchMapping("/application-items/{id}/workflow-status")
    public ResponseEntity<ApplicationItemResponse> updateWorkflowStatus(@PathVariable Integer id, @Valid @RequestBody
                                                                        ApplicationItemWorkflowStatusRequest request) {
        return ResponseEntity.ok(applicationItemService.updateWorkflowStatus(id, request.getWorkflowStatus()));
    }
}
