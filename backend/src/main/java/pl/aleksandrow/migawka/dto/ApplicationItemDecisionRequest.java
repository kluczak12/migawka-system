package pl.aleksandrow.migawka.dto;

import jakarta.validation.constraints.NotNull;
import pl.aleksandrow.migawka.model.Decision;

public class ApplicationItemDecisionRequest {
    @NotNull(message = "Decyzja jest wymagana")
    private Decision decision;


    public ApplicationItemDecisionRequest() {

    }

    public Decision getDecision() {
        return decision;
    }

    public void setDecision(Decision decision) {
        this.decision = decision;
    }
}
