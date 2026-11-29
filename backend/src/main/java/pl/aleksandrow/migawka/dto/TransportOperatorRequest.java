package pl.aleksandrow.migawka.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TransportOperatorRequest {
    @NotBlank(message = "Nazwa przewoźnika jest wymagana")
    @Size(max = 100, message = "Nazwa może mieć maksymalnie 100 znaków")
    private String name;


    public TransportOperatorRequest() {
    }

    public TransportOperatorRequest(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
