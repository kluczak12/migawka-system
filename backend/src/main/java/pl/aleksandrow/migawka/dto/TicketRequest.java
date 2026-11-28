package pl.aleksandrow.migawka.dto;

import jakarta.validation.constraints.*;

public class TicketRequest {
    @NotBlank(message = "Nazwa biletu jest wymagana")
    @Size(max = 150, message = "Nazwa może mieć maksymalnie 150 znaków")
    private String name;

    @NotNull(message = "Należy wskazać przewoźnika")
    @Positive(message = "ID przewoźnika musi być dodatnie")
    private Integer operatorId;

    @Size(max = 50, message = "Strefa może mieć maksymalnie 50 znaków")
    private String zone;

    @Size(max = 255, message = "Nazwa linii może mieć maksymalnie 255 znaków")
    private String lineName;

    @NotNull(message = "Czas obowiązywania biletu jest wymagany")
    @Positive(message = "Czas obowiązywania musi być większy od zera")
    private Integer durationDays;


    public TicketRequest() {
    }

    @AssertTrue(message = "Bilet musi mieć określoną strefę albo linię, ale nie obie")
    public boolean isZoneOrLineValid() {
        boolean hasZone = zone != null && !zone.isBlank();
        boolean hasLine = lineName != null && !lineName.isBlank();
        return hasZone ^ hasLine;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getOperatorId() {
        return operatorId;
    }

    public void setOperatorId(Integer operatorId) {
        this.operatorId = operatorId;
    }

    public String getZone() {
        return zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }

    public String getLineName() {
        return lineName;
    }

    public void setLineName(String lineName) {
        this.lineName = lineName;
    }

    public Integer getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(Integer durationDays) {
        this.durationDays = durationDays;
    }
}
