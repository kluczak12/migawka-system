package pl.aleksandrow.migawka.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "ticket_activation")
public class TicketActivation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ticket_activation_id")
    private Integer ticketActivationId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_item_id", unique = true, nullable = false)
    private ApplicationItem applicationItem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_price_id", nullable = false)
    private TicketPrice ticketPrice;

    @Column(name = "transport_card_id")
    private Integer transportCardId;

    @Column(name = "activation_date", nullable = false)
    private LocalDate activationDate;

    @Column(name = "valid_from")
    private LocalDate validFrom;

    @Column(name = "valid_until")
    private LocalDate validUntil;


    public TicketActivation() {
    }

    public Integer getTicketActivationId() {
        return ticketActivationId;
    }

    public void setTicketActivationId(Integer ticketActivationId) {
        this.ticketActivationId = ticketActivationId;
    }

    public LocalDate getValidUntil() {
        return validUntil;
    }

    public void setValidUntil(LocalDate validUntil) {
        this.validUntil = validUntil;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDate getActivationDate() {
        return activationDate;
    }

    public void setActivationDate(LocalDate activationDate) {
        this.activationDate = activationDate;
    }

    public Integer getTransportCardId() {
        return transportCardId;
    }

    public void setTransportCardId(Integer transportCardId) {
        this.transportCardId = transportCardId;
    }

    public TicketPrice getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(TicketPrice ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public ApplicationItem getApplicationItem() {
        return applicationItem;
    }

    public void setApplicationItem(ApplicationItem applicationItem) {
        this.applicationItem = applicationItem;
    }
}
