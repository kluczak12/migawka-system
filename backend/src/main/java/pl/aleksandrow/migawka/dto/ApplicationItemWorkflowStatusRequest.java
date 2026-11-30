package pl.aleksandrow.migawka.dto;

import jakarta.validation.constraints.NotNull;
import pl.aleksandrow.migawka.model.WorkflowStatus;

public class ApplicationItemWorkflowStatusRequest {
    @NotNull(message = "Status realizacji jest wymagany")
    private WorkflowStatus workflowStatus;


    public ApplicationItemWorkflowStatusRequest() {
    }

    public WorkflowStatus getWorkflowStatus() {
        return workflowStatus;
    }

    public void setWorkflowStatus(WorkflowStatus workflowStatus) {
        this.workflowStatus = workflowStatus;
    }
}
