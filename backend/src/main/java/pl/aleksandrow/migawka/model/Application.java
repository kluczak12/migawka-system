package pl.aleksandrow.migawka.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "application")
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "application_id")
    private Integer applicationId;

    @ManyToOne
    @JoinColumn(name = "applicant_id", nullable = false)
    private Resident applicant;

    @ManyToOne
    @JoinColumn(name = "beneficiary_id", nullable = false)
    private Resident beneficiary;

    @ManyToOne
    @JoinColumn(name = "ticket_id", nullable = false)
    private Ticket ticket;

    @Column(name = "register_number")
    private Integer registerNumber;

    @Column(name = "received_date", nullable = false)
    private LocalDate receivedDate;

    @Column(name = "calendar_year", nullable = false)
    private Integer calendarYear;

    @Column(name = "half_year", nullable = false)
    private Integer halfYear;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Decision decision = Decision.PENDING;

    @Enumerated(EnumType.STRING)
    @Column(name = "workflow_status", nullable = false)
    private WorkflowStatus workflowStatus = WorkflowStatus.SUBMITTED;


    public Application() {
    }

    public Application(Resident applicant, Resident beneficiary, Ticket ticket, Integer registerNumber, LocalDate receivedDate, Integer calendarYear, Integer halfYear, Decision decision, WorkflowStatus workflowStatus) {
        this.applicant = applicant;
        this.beneficiary = beneficiary;
        this.ticket = ticket;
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

    public void setApplicationId(Integer applicationId) {
        this.applicationId = applicationId;
    }

    public Resident getApplicant() {
        return applicant;
    }

    public void setApplicant(Resident applicant) {
        this.applicant = applicant;
    }

    public Resident getBeneficiary() {
        return beneficiary;
    }

    public void setBeneficiary(Resident beneficiary) {
        this.beneficiary = beneficiary;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public Integer getRegisterNumber() {
        return registerNumber;
    }

    public void setRegisterNumber(Integer registerNumber) {
        this.registerNumber = registerNumber;
    }

    public LocalDate getReceivedDate() {
        return receivedDate;
    }

    public void setReceivedDate(LocalDate receivedDate) {
        this.receivedDate = receivedDate;
    }

    public Integer getCalendarYear() {
        return calendarYear;
    }

    public void setCalendarYear(Integer calendarYear) {
        this.calendarYear = calendarYear;
    }

    public Integer getHalfYear() {
        return halfYear;
    }

    public void setHalfYear(Integer halfYear) {
        this.halfYear = halfYear;
    }

    public Decision getDecision() {
        return decision;
    }

    public void setDecision(Decision decision) {
        this.decision = decision;
    }

    public WorkflowStatus getWorkflowStatus() {
        return workflowStatus;
    }

    public void setWorkflowStatus(WorkflowStatus workflowStatus) {
        this.workflowStatus = workflowStatus;
    }
}
