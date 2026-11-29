package pl.aleksandrow.migawka.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TicketPriceResponse {
    private Integer ticketPriceId;
    private Integer ticketId;
    private String ticketName;
    private BigDecimal price;
    private LocalDate validFrom;
    private LocalDate validUntil;


    public TicketPriceResponse(Integer ticketPriceId, Integer ticketId, String ticketName, BigDecimal price, LocalDate validFrom, LocalDate validUntil) {
        this.ticketPriceId = ticketPriceId;
        this.ticketId = ticketId;
        this.ticketName = ticketName;
        this.price = price;
        this.validFrom = validFrom;
        this.validUntil = validUntil;
    }

    public Integer getTicketPriceId() {
        return ticketPriceId;
    }

    public Integer getTicketId() {
        return ticketId;
    }

    public String getTicketName() {
        return ticketName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public LocalDate getValidUntil() {
        return validUntil;
    }
}
