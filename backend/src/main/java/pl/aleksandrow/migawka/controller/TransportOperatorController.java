package pl.aleksandrow.migawka.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pl.aleksandrow.migawka.dto.TransportOperatorRequest;
import pl.aleksandrow.migawka.dto.TransportOperatorResponse;
import pl.aleksandrow.migawka.model.TransportOperator;
import pl.aleksandrow.migawka.service.TransportOperatorService;

import java.util.List;

@RestController
@RequestMapping("/api/operators")
public class TransportOperatorController {
    private final TransportOperatorService operatorService;


    public TransportOperatorController(TransportOperatorService operatorService) {
        this.operatorService = operatorService;
    }

    @GetMapping
    public List<TransportOperatorResponse> getAllOperators() {
        return operatorService.getAllOperators().stream().map(operator -> new TransportOperatorResponse(
                operator.getOperatorId(),
                operator.getName()
        )).toList();
    }

    @GetMapping("/{id}")
    public TransportOperatorResponse getOperatorById(@PathVariable Integer id) {
        TransportOperator operator = operatorService.getOperatorById(id);
        return new TransportOperatorResponse(
                operator.getOperatorId(),
                operator.getName()
        );
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransportOperatorResponse createOperator(@Valid @RequestBody TransportOperatorRequest request) {
        TransportOperator operator = new TransportOperator(request.getName());
        TransportOperator savedOperator = operatorService.createOperator(operator);
        return new TransportOperatorResponse(
                savedOperator.getOperatorId(),
                savedOperator.getName()
        );
    }

}
