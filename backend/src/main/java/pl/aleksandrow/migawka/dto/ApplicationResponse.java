package pl.aleksandrow.migawka.dto;

import pl.aleksandrow.migawka.model.Decision;
import pl.aleksandrow.migawka.model.WorkflowStatus;

import java.time.LocalDate;

public class ApplicationResponse {
    private Integer applicationId;
    private Integer applicantId;
    private String applicantName;
    private Integer beneficiaryId;
    private String beneficiaryName;
    private Integer ticketId;
    private String ticketName;
    private Integer registerNumber;
    private LocalDate receivedDate;
    private Integer calendarYear;
    private Integer halfYear;
    private Decision decision;
    private WorkflowStatus workflowStatus;


    public ApplicationResponse(Integer applicationId, Integer applicantId, String applicantName, Integer beneficiaryId, String beneficiaryName, Integer ticketId, String ticketName, Integer registerNumber, LocalDate receivedDate, Integer calendarYear, Integer halfYear, Decision decision, WorkflowStatus workflowStatus) {
        this.applicationId = applicationId;
        this.applicantId = applicantId;
        this.applicantName = applicantName;
        this.beneficiaryId = beneficiaryId;
        this.beneficiaryName = beneficiaryName;
        this.ticketId = ticketId;
        this.ticketName = ticketName;
        this.registerNumber = registerNumber;
        this.receivedDate = receivedDate;
        this.calendarYear = calendarYear;
        this.halfYear = halfYear;
        this.decision = decision;
        this.workflowStatus = workflowStatus;
    }

    public Integer getApplicationId() {
        return applicationId;
    }

    public Integer getApplicantId() {
        return applicantId;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public Integer getBeneficiaryId() {
        return beneficiaryId;
    }

    public String getBeneficiaryName() {
        return beneficiaryName;
    }

    public Integer getTicketId() {
        return ticketId;
    }

    public String getTicketName() {
        return ticketName;
    }

    public Integer getRegisterNumber() {
        return registerNumber;
    }

    public LocalDate getReceivedDate() {
        return receivedDate;
    }

    public Integer getCalendarYear() {
        return calendarYear;
    }

    public Integer getHalfYear() {
        return halfYear;
    }

    public Decision getDecision() {
        return decision;
    }

    public WorkflowStatus getWorkflowStatus() {
        return workflowStatus;
    }
}
