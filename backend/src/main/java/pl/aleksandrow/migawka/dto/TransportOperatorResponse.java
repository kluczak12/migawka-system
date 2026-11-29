package pl.aleksandrow.migawka.dto;

public class TransportOperatorResponse {
    private Integer operatorId;
    private String name;


    public TransportOperatorResponse(Integer operatorId, String name) {
        this.operatorId = operatorId;
        this.name = name;
    }

    public Integer getOperatorId() {
        return operatorId;
    }

    public String getName() {
        return name;
    }
}
