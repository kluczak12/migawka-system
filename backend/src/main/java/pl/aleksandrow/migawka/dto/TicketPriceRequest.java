package pl.aleksandrow.migawka.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TicketPriceRequest {
    @NotNull(message = "Należy wskazać bilet")
    @Positive(message = "ID biletu musi być dodatnie")
    private Integer ticketId;

    @NotNull(message = "Cena jest wymagana")
    @DecimalMin(value = "0.00", message = "Cena nie może być ujemna")
    @Digits(integer = 8, fraction = 2, message = "Cena może mieć maksymalnie 2 miejsca po przecinku")
    private BigDecimal price;

    @NotNull(message = "Data rozpoczęcia obowiązywania ceny jest wymagana")
    private LocalDate validFrom;

    private LocalDate validUntil;


    public TicketPriceRequest() {
    }

    @AssertTrue(message = "Data końcowa nie może być wcześniejsza niż początkowa")
    public boolean isDateRnageValid() {
        return validFrom == null || validUntil == null || !validUntil.isBefore(validFrom);
    }

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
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
