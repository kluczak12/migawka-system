package pl.aleksandrow.migawka.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public class TicketActivationRequest {
    @NotNull(message = "ID ceny biletu jest wymagane")
    @Positive(message = "ID ceny biletu musi być dodatnie")
    private Integer ticketPriceId;

    private Integer transportCardId;

//    @NotNull(message = "Data aktywacji jest wymagana")
//    private LocalDate activationDate;

    private LocalDate validFrom;
    private LocalDate validUntil;


    @AssertTrue(message = "Obie daty muszą być podane razem albo obie pozostawione puste")
    public boolean isValidityPeriodValid() {
        if (validFrom == null && validUntil == null) {
            return true;
        }
        if (validFrom == null || validUntil == null) {
            return false;
        }

        return !validUntil.isBefore(validFrom);
    }

    public Integer getTicketPriceId() {
        return ticketPriceId;
    }

    public void setTicketPriceId(Integer ticketPriceId) {
        this.ticketPriceId = ticketPriceId;
    }

    public Integer getTransportCardId() {
        return transportCardId;
    }

    public void setTransportCardId(Integer transportCardId) {
        this.transportCardId = transportCardId;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDate getValidUntil() {
        return validUntil;
    }

    public void setValidUntil(LocalDate validUntil) {
        this.validUntil = validUntil;
    }
}
