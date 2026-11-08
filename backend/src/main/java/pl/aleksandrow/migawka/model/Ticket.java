package pl.aleksandrow.migawka.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "ticket")
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ticket_id")
    private Integer ticketId;

    @Column(nullable = false, length = 150)
    private String name;

    @ManyToOne
    @JoinColumn(name = "operator_id", nullable = false)
    private TransportOperator operator;

    @Column(length = 50)
    private String zone;

    @Column(name = "line_name", length = 255)
    private String lineName;

    @Positive
    @Column(name = "duration_days", nullable = false)
    private Integer durationDays;


    public Ticket() {
    }

    public Ticket(String name, TransportOperator operator, String zone, String lineName, Integer durationDays) {
        this.name = name;
        this.operator = operator;
        this.zone = zone;
        this.lineName = lineName;
        this.durationDays = durationDays;
    }
}
