package pl.aleksandrow.migawka.dto;

public class TicketResponse {
    private Integer ticketId;
    private String name;
    private Integer operatorId;
    private String operatorName;
    private String zone;
    private String lineName;
    private Integer durationDays;


    public TicketResponse(Integer ticketId, String name, Integer operatorId, String operatorName, String zone, String lineName, Integer durationDays) {
        this.ticketId = ticketId;
        this.name = name;
        this.operatorId = operatorId;
        this.operatorName = operatorName;
        this.zone = zone;
        this.lineName = lineName;
        this.durationDays = durationDays;
    }

    public Integer getTicketId() {
        return ticketId;
    }

    public String getName() {
        return name;
    }

    public Integer getOperatorId() {
        return operatorId;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public String getZone() {
        return zone;
    }

    public String getLineName() {
        return lineName;
    }

    public Integer getDurationDays() {
        return durationDays;
    }
}
