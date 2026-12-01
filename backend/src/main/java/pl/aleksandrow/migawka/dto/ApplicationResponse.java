package pl.aleksandrow.migawka.dto;

import pl.aleksandrow.migawka.model.Decision;
import pl.aleksandrow.migawka.model.WorkflowStatus;

import java.time.LocalDate;
import java.util.List;

public class ApplicationResponse {
    private Integer applicationId;
    private Integer applicantId;
    private String applicantName;
    private Integer beneficiaryId;
    private String beneficiaryName;
    private LocalDate receivedDate;
    private List<ApplicationItemResponse> items;
    private String notes;


    public ApplicationResponse() {
    }

    public ApplicationResponse(Integer applicationId, Integer applicantId, String applicantName, Integer beneficiaryId, String beneficiaryName, LocalDate receivedDate, List<ApplicationItemResponse> items, String notes) {
        this.applicationId = applicationId;
        this.applicantId = applicantId;
        this.applicantName = applicantName;
        this.beneficiaryId = beneficiaryId;
        this.beneficiaryName = beneficiaryName;
        this.receivedDate = receivedDate;
        this.items = items;
        this.notes = notes;
    }

    public Integer getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Integer applicationId) {
        this.applicationId = applicationId;
    }

    public Integer getApplicantId() {
        return applicantId;
    }

    public void setApplicantId(Integer applicantId) {
        this.applicantId = applicantId;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public Integer getBeneficiaryId() {
        return beneficiaryId;
    }

    public void setBeneficiaryId(Integer beneficiaryId) {
        this.beneficiaryId = beneficiaryId;
    }

    public String getBeneficiaryName() {
        return beneficiaryName;
    }

    public void setBeneficiaryName(String beneficiaryName) {
        this.beneficiaryName = beneficiaryName;
    }

    public LocalDate getReceivedDate() {
        return receivedDate;
    }

    public void setReceivedDate(LocalDate receivedDate) {
        this.receivedDate = receivedDate;
    }

    public List<ApplicationItemResponse> getItems() {
        return items;
    }

    public void setItems(List<ApplicationItemResponse> items) {
        this.items = items;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
