package pl.aleksandrow.migawka.service;

import org.springframework.stereotype.Service;
import pl.aleksandrow.migawka.exception.ResourceNotFoundException;
import pl.aleksandrow.migawka.model.TransportOperator;
import pl.aleksandrow.migawka.repository.TransportOperatorRepository;

import java.util.List;

@Service
public class TransportOperatorService {
    private final TransportOperatorRepository operatorRepository;


    public TransportOperatorService(TransportOperatorRepository operatorRepository) {
        this.operatorRepository = operatorRepository;
    }

    public List<TransportOperator> getAllOperators() {
        return operatorRepository.findAll();
    }

    public TransportOperator getOperatorById(Integer id) {
        return operatorRepository.findById(id) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono przewoźnika o ID: " + id));
    }

    public TransportOperator createOperator(TransportOperator operator) {
        return operatorRepository.save(operator);
    }
}
