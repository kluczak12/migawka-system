package pl.aleksandrow.migawka.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ApplicationRequest {
    @NotNull(message = "ID wnioskodawcy jest wymagane")
    @Positive(message = "ID wnioskodawcy musi być dodatnie")
    private Integer applicantId;

    @NotNull(message = "ID beneficjenta jest wymagane")
    @Positive(message = "ID beneficjenta musi być dodatnie")
    private Integer beneficiaryId;

    @NotNull(message = "ID biletu jest wymagane")
    @Positive(message = "ID biletu musi być dodatnie")
    private Integer ticketId;

    @Positive(message = "Numer porządkowy musi być dodatni")
    private Integer registerNumber;


    public ApplicationRequest() {
    }

    public Integer getApplicantId() {
        return applicantId;
    }

    public void setApplicantId(Integer applicantId) {
        this.applicantId = applicantId;
    }

    public Integer getBeneficiaryId() {
        return beneficiaryId;
    }

    public void setBeneficiaryId(Integer beneficiaryId) {
        this.beneficiaryId = beneficiaryId;
    }

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public Integer getRegisterNumber() {
        return registerNumber;
    }

    public void setRegisterNumber(Integer registerNumber) {
        this.registerNumber = registerNumber;
    }
}
