package pl.aleksandrow.migawka.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.aleksandrow.migawka.exception.ResourceNotFoundException;
import pl.aleksandrow.migawka.model.TransportOperator;
import pl.aleksandrow.migawka.repository.TransportOperatorRepository;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TransportOperatorServiceTest {
    @Mock
    private TransportOperatorRepository operatorRepository;

    @InjectMocks
    private TransportOperatorService operatorService;


    @Test
    void returnAllOperators() {
        TransportOperator operator1 = new TransportOperator("MPK Łódź");
        TransportOperator operator2 = new TransportOperator("FKF");
        List<TransportOperator> operators = List.of(operator1, operator2);
        when(operatorRepository.findAll()).thenReturn(operators);

        List<TransportOperator> result = operatorService.getAllOperators();
        assertThat(result).hasSize(2);
        assertThat(result).containsExactly(operator1, operator2);
        verify(operatorRepository).findAll();
    }

    @Test
    void returnOperatorById() {
        TransportOperator operator = new TransportOperator("MPK Łódź");
        when(operatorRepository.findById(1)).thenReturn(Optional.of(operator));
        TransportOperator result = operatorService.getOperatorById(1);
        assertThat(result).isSameAs(operator);
        verify(operatorRepository).findById(1);
    }

    @Test
    void throwExceptionWhenOperatorDoesNotExist() {
        when(operatorRepository.findById(1)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> operatorService.getOperatorById(1)).isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Nie znaleziono przewoźnika o ID: 1");
        verify(operatorRepository).findById(1);
    }

    @Test
    void createOperator() {
        TransportOperator operator = new TransportOperator("MPK Łódź");
        when(operatorRepository.save(operator)).thenReturn(operator);

        TransportOperator result = operatorService.createOperator(operator);
        assertThat(result).isSameAs(operator);
        assertThat(result.getName()).isEqualTo("MPK Łódź");
        verify(operatorRepository).save(operator);
    }
}
