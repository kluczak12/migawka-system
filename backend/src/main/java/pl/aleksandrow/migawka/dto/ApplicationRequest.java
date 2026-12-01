package pl.aleksandrow.migawka.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public class ApplicationRequest {
    @NotNull(message = "ID wnioskodawcy jest wymagane")
    @Positive(message = "ID wnioskodawcy musi być dodatnie")
    private Integer applicantId;

    @NotNull(message = "ID beneficjenta jest wymagane")
    @Positive(message = "ID beneficjenta musi być dodatnie")
    private Integer beneficiaryId;

    @NotEmpty(message = "Wniosek musi zawierać przynajmniej jeden bilet")
    private List<@NotNull Integer> ticketIds;

    private String notes;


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

    public List<Integer> getTicketIds() {
        return ticketIds;
    }

    public void setTicketIds(List<Integer> ticketIds) {
        this.ticketIds = ticketIds;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
