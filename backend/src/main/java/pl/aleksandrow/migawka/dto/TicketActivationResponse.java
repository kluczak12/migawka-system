package pl.aleksandrow.migawka.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TicketActivationResponse {
    private Integer ticketActivationId;
    private Integer applicationItemId;
    private Integer ticketId;
    private String ticketName;
    private Integer ticketPriceId;
    private BigDecimal price;
    private Integer transportCardId;
    private LocalDate activationDate;
    private LocalDate validFrom;
    private LocalDate validUntil;


    public TicketActivationResponse() {
    }

    public TicketActivationResponse(Integer ticketActivationId, Integer applicationItemId, Integer ticketId, String ticketName, Integer ticketPriceId, BigDecimal price, Integer transportCardId, LocalDate activationDate, LocalDate validFrom, LocalDate validUntil) {
        this.ticketActivationId = ticketActivationId;
        this.applicationItemId = applicationItemId;
        this.ticketId = ticketId;
        this.ticketName = ticketName;
        this.ticketPriceId = ticketPriceId;
        this.price = price;
        this.transportCardId = transportCardId;
        this.activationDate = activationDate;
        this.validFrom = validFrom;
        this.validUntil = validUntil;
    }

    public Integer getTicketActivationId() {
        return ticketActivationId;
    }

    public Integer getApplicationItemId() {
        return applicationItemId;
    }

    public Integer getTicketId() {
        return ticketId;
    }

    public String getTicketName() {
        return ticketName;
    }

    public Integer getTicketPriceId() {
        return ticketPriceId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getTransportCardId() {
        return transportCardId;
    }

    public LocalDate getActivationDate() {
        return activationDate;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public LocalDate getValidUntil() {
        return validUntil;
    }
}
