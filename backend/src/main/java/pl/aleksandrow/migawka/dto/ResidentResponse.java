package pl.aleksandrow.migawka.dto;

public class ResidentResponse {
    private Integer residentId;
    private String firstName;
    private String lastName;
    private String pesel;
    private boolean archived;


    public ResidentResponse(Integer residentId, String firstName, String lastName, String pesel, boolean archived) {
        this.residentId = residentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.pesel = pesel;
        this.archived = archived;
    }

    public Integer getResidentId() {
        return residentId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPesel() {
        return pesel;
    }

    public boolean isArchived() {
        return archived;
    }
}
