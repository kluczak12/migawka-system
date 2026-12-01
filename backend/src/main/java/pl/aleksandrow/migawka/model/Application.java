package pl.aleksandrow.migawka.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "application")
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "application_id")
    private Integer applicationId;

//  powiązana encja ładuje się dopiero przy odwołaniu do niej w transakcji, co ogranicza zbędne zapytania przy listach
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "applicant_id", nullable = false)
    private Resident applicant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "beneficiary_id", nullable = false)
    private Resident beneficiary;

    @Column(name = "received_date", nullable = false)
    private LocalDate receivedDate;

//  mappedBy="application": relacją zarządza pole "application" po stronie elementu podrzędnego
//  cascade=ALL: operacje zapisu/usunięcia przechodzą na elementy
//  orphanRemoval=true: automatyczne usunięcie z bazy rekordów usuniętych z kolekcji
    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ApplicationItem> items = new ArrayList<>();

    @Column(columnDefinition = "TEXT")
    private String notes;


    public Application() {
    }

    public Application(Resident applicant, Resident beneficiary, LocalDate receivedDate, String notes) {
        this.applicant = applicant;
        this.beneficiary = beneficiary;
        this.receivedDate = receivedDate;
        this.notes = notes;
    }

    public void addItem(ApplicationItem item) {
        items.add(item);
        item.setApplication(this);
    }

    public void removeItem(ApplicationItem item) {
        items.remove(item);
        item.setApplication(null);
    }

    public List<ApplicationItem> getItems() {
        return items;
    }

    public void setItems(List<ApplicationItem> items) {
        this.items = items;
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

    public LocalDate getReceivedDate() {
        return receivedDate;
    }

    public void setReceivedDate(LocalDate receivedDate) {
        this.receivedDate = receivedDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
