package pl.aleksandrow.migawka.model;

import jakarta.persistence.*;

@Entity
@Table(name = "transport_operator")
public class TransportOperator {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "operator_id")
    private Integer operatorId;

    @Column(nullable = false, length = 100)
    private String name;


    public TransportOperator() {
    }

    public TransportOperator(String name) {
        this.name = name;
    }

    public Integer getOperatorId() {
        return operatorId;
    }

    public void setOperatorId(Integer operatorId) {
        this.operatorId = operatorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
