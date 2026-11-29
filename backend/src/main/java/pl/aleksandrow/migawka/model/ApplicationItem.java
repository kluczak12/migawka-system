package pl.aleksandrow.migawka.model;

import jakarta.persistence.*;

@Entity
@Table(name = "application_item")
public class ApplicationItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "application_item_id")
    private Integer applicationItemId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id", nullable = false)
    private Application application;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id", nullable = false)
    private Ticket ticket;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Decision decision = Decision.PENDING;

    @Enumerated(EnumType.STRING)
    @Column(name = "workflow_status", nullable = false, length = 30)
    private WorkflowStatus workflowStatus = WorkflowStatus.SUBMITTED;

    @OneToOne(mappedBy = "applicationItem", cascade = CascadeType.ALL, orphanRemoval = true)
    private TicketActivation activation;


    public ApplicationItem() {
    }

    public ApplicationItem(Ticket ticket) {
        this.ticket = ticket;
    }

    public Integer getApplicationItemId() {
        return applicationItemId;
    }

    public void setApplicationItemId(Integer applicationItemId) {
        this.applicationItemId = applicationItemId;
    }

    public Application getApplication() {
        return application;
    }

    public void setApplication(Application application) {
        this.application = application;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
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

    public TicketActivation getActivation() {
        return activation;
    }

    public void setActivation(TicketActivation activation) {
        this.activation = activation;

        if (activation != null) {
            activation.setApplicationItem(this);
        }
    }
}
