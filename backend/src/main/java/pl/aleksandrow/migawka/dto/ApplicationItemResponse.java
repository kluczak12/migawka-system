package pl.aleksandrow.migawka.dto;

public class ApplicationItemResponse {
    private Integer applicationItemId;
    private Integer ticketId;
    private String ticketName;
    private String decision;
    private String workflowStatus;


    public ApplicationItemResponse() {
    }

    public ApplicationItemResponse(Integer applicationItemId, Integer ticketId, String ticketName, String decision, String workflowStatus) {
        this.applicationItemId = applicationItemId;
        this.ticketId = ticketId;
        this.ticketName = ticketName;
        this.decision = decision;
        this.workflowStatus = workflowStatus;
    }

    public Integer getApplicationItemId() {
        return applicationItemId;
    }

    public void setApplicationItemId(Integer applicationItemId) {
        this.applicationItemId = applicationItemId;
    }

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public String getTicketName() {
        return ticketName;
    }

    public void setTicketName(String ticketName) {
        this.ticketName = ticketName;
    }

    public String getDecision() {
        return decision;
    }

    public void setDecision(String decision) {
        this.decision = decision;
    }

    public String getWorkflowStatus() {
        return workflowStatus;
    }

    public void setWorkflowStatus(String workflowStatus) {
        this.workflowStatus = workflowStatus;
    }
}
