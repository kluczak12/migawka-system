package pl.aleksandrow.migawka.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.aleksandrow.migawka.dto.TicketActivationRequest;
import pl.aleksandrow.migawka.dto.TicketActivationResponse;
import pl.aleksandrow.migawka.exception.ResourceConflictException;
import pl.aleksandrow.migawka.exception.ResourceNotFoundException;
import pl.aleksandrow.migawka.model.ApplicationItem;
import pl.aleksandrow.migawka.model.Ticket;
import pl.aleksandrow.migawka.model.TicketActivation;
import pl.aleksandrow.migawka.model.TicketPrice;
import pl.aleksandrow.migawka.repository.ApplicationItemRepository;
import pl.aleksandrow.migawka.repository.TicketActivationRepository;
import pl.aleksandrow.migawka.repository.TicketPriceRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TicketActivationTest {
    @Mock
    private TicketActivationRepository ticketActivationRepository;

    @Mock
    private ApplicationItemRepository applicationItemRepository;

    @Mock
    private TicketPriceRepository ticketPriceRepository;

    @Mock
    private ApplicationItem item;

    @Mock
    private Ticket ticket;

    @Mock
    private TicketPrice ticketPrice;

    @InjectMocks
    private TicketActivationService ticketActivationService;

// lenient: informuje, że dane zachowanie mocka jest opcjonalne. Jeżeli test go nie wykorzysta, Mockito nie zgłosi błędu
    @BeforeEach
    void setUp() {
        lenient().when(item.getApplicationItemId()).thenReturn(10);
        lenient().when(item.getTicket()).thenReturn(ticket);
        lenient().when(ticket.getTicketId()).thenReturn(1);
        lenient().when(ticket.getName()).thenReturn("Bilet miesięczny");
        lenient().when(ticketPrice.getTicketPriceId()).thenReturn(5);
        lenient().when(ticketPrice.getTicket()).thenReturn(ticket);
        lenient().when(ticketPrice.getPrice())
                .thenReturn(new BigDecimal("50.00"));
    }

    private TicketActivationRequest createRequest(Integer priceId, Integer cardId, LocalDate validFrom,
                                                  LocalDate validUntil) {
        TicketActivationRequest request = new TicketActivationRequest();
        request.setTicketPriceId(priceId);
        request.setTransportCardId(cardId);
        request.setValidFrom(validFrom);
        request.setValidUntil(validUntil);
        return request;
    }

    private void mockValidPrice() {
        when(ticketPriceRepository.findById(5)).thenReturn(Optional.of(ticketPrice));
    }

    private TicketActivation createExistingActivation() {
        TicketActivation activation = new TicketActivation();
        activation.setTicketActivationId(100);
        activation.setApplicationItem(item);
        activation.setTicketPrice(ticketPrice);
        activation.setTransportCardId(123456);
        activation.setActivationDate(LocalDate.of(2026, 12, 1));
        activation.setValidFrom(LocalDate.of(2026, 12, 1));
        activation.setValidUntil(LocalDate.of(2026, 12, 31));
        return activation;
    }

//    Create
    @Test
    void createActivation() {
        LocalDate validFrom = LocalDate.of(2026, 12, 1);
        LocalDate validUntil = LocalDate.of(2026, 12, 31);

        when(applicationItemRepository.findById(10)).thenReturn(Optional.of(item));
        when(ticketActivationRepository.existsByApplicationItem_ApplicationItemId(10)).thenReturn(false);
        mockValidPrice();
        when(ticketActivationRepository.save(any(TicketActivation.class))).thenAnswer(invocation -> {
                    TicketActivation activation = invocation.getArgument(0);
                    activation.setTicketActivationId(100);
                    return activation;
                });

        TicketActivationResponse result = ticketActivationService.createActivation(10,
                        createRequest(5, 123456, validFrom, validUntil));

        assertThat(result.getTicketActivationId()).isEqualTo(100);
        assertThat(result.getApplicationItemId()).isEqualTo(10);
        assertThat(result.getTicketId()).isEqualTo(1);
        assertThat(result.getTicketName()).isEqualTo("Bilet miesięczny");
        assertThat(result.getTicketPriceId()).isEqualTo(5);
        assertThat(result.getPrice()).isEqualByComparingTo("50.00");
        assertThat(result.getTransportCardId()).isEqualTo(123456);
        assertThat(result.getActivationDate()).isEqualTo(LocalDate.now());
        assertThat(result.getValidFrom()).isEqualTo(validFrom);
        assertThat(result.getValidUntil()).isEqualTo(validUntil);

        verify(item).setActivation(any(TicketActivation.class));
        verify(ticketActivationRepository).save(any(TicketActivation.class));
    }

    @Test
    void createActivationWithoutValidityDates() {
        when(applicationItemRepository.findById(10)).thenReturn(Optional.of(item));
        when(ticketActivationRepository.existsByApplicationItem_ApplicationItemId(10)).thenReturn(false);
        mockValidPrice();
        when(ticketActivationRepository.save(any(TicketActivation.class))).thenAnswer(invocation ->
                invocation.getArgument(0));

        TicketActivationResponse result = ticketActivationService.createActivation(10,
                        createRequest(5, null, null, null));

        assertThat(result.getValidFrom()).isNull();
        assertThat(result.getValidUntil()).isNull();
        assertThat(result.getTransportCardId()).isNull();
        assertThat(result.getActivationDate()).isEqualTo(LocalDate.now());
    }

    @Test
    void throwExceptionWhenItemDoesNotExistDuringCreation() {
        when(applicationItemRepository.findById(10)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> ticketActivationService.createActivation(10,
                    createRequest(5, 123456,null, null)))
                    .isInstanceOf(ResourceNotFoundException.class).hasMessageContaining("10");
        verifyNoInteractions(ticketActivationRepository, ticketPriceRepository);
    }

    @Test
    void rejectSecondActivationForSameItem() {
        when(applicationItemRepository.findById(10)).thenReturn(Optional.of(item));
        when(ticketActivationRepository.existsByApplicationItem_ApplicationItemId(10)).thenReturn(true);

        assertThatThrownBy(() -> ticketActivationService.createActivation(10,
                        createRequest(5, 123456,null, null)))
                        .isInstanceOf(ResourceConflictException.class);
        verify(ticketActivationRepository, never()).save(any());
        verifyNoInteractions(ticketPriceRepository);
    }

    @Test
    void throwExceptionWhenPriceDoesNotExistDuringCreation() {
        when(applicationItemRepository.findById(10)).thenReturn(Optional.of(item));
        when(ticketActivationRepository.existsByApplicationItem_ApplicationItemId(10)).thenReturn(false);
        when(ticketPriceRepository.findById(5)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> ticketActivationService.createActivation(10,
                        createRequest(5, 123456,null, null)))
                        .isInstanceOf(ResourceNotFoundException.class).hasMessageContaining("5");
        verify(ticketActivationRepository, never()).save(any());
    }

    @Test
    void rejectPriceForDifferentTicketDuringCreation() {
        Ticket anotherTicket = mock(Ticket.class);
        when(anotherTicket.getTicketId()).thenReturn(2);
        when(ticketPrice.getTicket()).thenReturn(anotherTicket);
        when(applicationItemRepository.findById(10)).thenReturn(Optional.of(item));
        when(ticketActivationRepository.existsByApplicationItem_ApplicationItemId(10)).thenReturn(false);

        mockValidPrice();
        assertThatThrownBy(() -> ticketActivationService.createActivation(10,
                        createRequest(5, 123456,null, null)))
                        .isInstanceOf(ResourceConflictException.class);
        verify(ticketActivationRepository, never()).save(any());
    }

//    Update
    @Test
    void updateActivation() {
        TicketActivation activation = createExistingActivation();
        LocalDate validFrom = LocalDate.of(2027, 1, 1);
        LocalDate validUntil = LocalDate.of(2027, 1, 31);

        when(ticketActivationRepository.findByApplicationItem_ApplicationItemId(10)).thenReturn(Optional.of(activation));
        mockValidPrice();
        when(ticketActivationRepository.save(any(TicketActivation.class))).thenAnswer(invocation ->
                invocation.getArgument(0));

        TicketActivationResponse result = ticketActivationService.updateActivation(10,
                        createRequest(5, 654321, validFrom, validUntil));

        assertThat(result.getTicketActivationId()).isEqualTo(100);
        assertThat(result.getTransportCardId()).isEqualTo(654321);
        assertThat(result.getActivationDate()).isEqualTo(LocalDate.now());
        assertThat(result.getValidFrom()).isEqualTo(validFrom);
        assertThat(result.getValidUntil()).isEqualTo(validUntil);
        verify(ticketActivationRepository).save(activation);
    }

    @Test
    void throwExceptionWhenActivationDoesNotExistDuringUpdate() {
        when(ticketActivationRepository.findByApplicationItem_ApplicationItemId(10)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> ticketActivationService.updateActivation(10,
                createRequest(5, 123456, null, null)))
                .isInstanceOf(ResourceNotFoundException.class).hasMessageContaining("10");
        verifyNoInteractions(ticketPriceRepository);
    }

    @Test
    void throwExceptionWhenPriceDoesNotExistDuringUpdate() {
        TicketActivation activation = createExistingActivation();

        when(ticketActivationRepository.findByApplicationItem_ApplicationItemId(10)).thenReturn(Optional.of(activation));
        when(ticketPriceRepository.findById(5)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> ticketActivationService.updateActivation(10,
                createRequest(5, 123456, null, null)))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(ticketActivationRepository, never()).save(any());
    }

    @Test
    void rejectPriceForDifferentTicketDuringUpdate() {
        TicketActivation activation = createExistingActivation();
        Ticket anotherTicket = mock(Ticket.class);
        when(anotherTicket.getTicketId()).thenReturn(2);
        when(ticketPrice.getTicket()).thenReturn(anotherTicket);
        when(ticketActivationRepository.findByApplicationItem_ApplicationItemId(10)).thenReturn(Optional.of(activation));

        mockValidPrice();
        assertThatThrownBy(() -> ticketActivationService.updateActivation(10,
                createRequest(5, 123456, null, null)))
                .isInstanceOf(ResourceConflictException.class);
        verify(ticketActivationRepository, never()).save(any());
    }

//    Get
    @Test
    void returnActivation() {
        TicketActivation activation = createExistingActivation();
        when(ticketActivationRepository.findByApplicationItem_ApplicationItemId(10)).thenReturn(Optional.of(activation));
        TicketActivationResponse result = ticketActivationService.getActivation(10);

        assertThat(result.getTicketActivationId()).isEqualTo(100);
        assertThat(result.getApplicationItemId()).isEqualTo(10);
        assertThat(result.getTicketId()).isEqualTo(1);
        assertThat(result.getTicketName()).isEqualTo("Bilet miesięczny");
        assertThat(result.getTicketPriceId()).isEqualTo(5);
        assertThat(result.getPrice()).isEqualByComparingTo("50.00");
        assertThat(result.getTransportCardId()).isEqualTo(123456);
        assertThat(result.getActivationDate()).isEqualTo(LocalDate.of(2026, 12, 1));
        assertThat(result.getValidFrom()).isEqualTo(LocalDate.of(2026, 12, 1));
        assertThat(result.getValidUntil()).isEqualTo(LocalDate.of(2026, 12, 31));
    }

    @Test
    void showExceptionWhenActivationDoesNotExistDuringGet() {
        when(ticketActivationRepository.findByApplicationItem_ApplicationItemId(10)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> ticketActivationService.getActivation(10))
                .isInstanceOf(ResourceNotFoundException.class).hasMessageContaining("10");
    }
}
