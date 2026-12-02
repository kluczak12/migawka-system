package pl.aleksandrow.migawka.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.aleksandrow.migawka.exception.ResourceNotFoundException;
import pl.aleksandrow.migawka.model.Resident;
import pl.aleksandrow.migawka.repository.ResidentRepository;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ResidentServiceTest {
    @Mock
    private ResidentRepository residentRepository;

    @InjectMocks
    private ResidentService residentService;

    @Test
    void returnAllActiveResidents() {
        Resident resident1 = new Resident("Jan", "Kowalski");
        Resident resident2 = new Resident("Anna", "Nowak");
        List<Resident> residents = List.of(resident1, resident2);
        when(residentRepository.findAllByArchivedFalse()).thenReturn(residents);

        List<Resident> result = residentService.getAllResidents();
        assertThat(result).hasSize(2);
        assertThat(result).containsExactly(resident1, resident2);
        verify(residentRepository).findAllByArchivedFalse();
    }

    @Test
    void returnResidentById() {
        Resident resident = new Resident("Jan", "Kowalski");
        when(residentRepository.findById(1)).thenReturn(Optional.of(resident));
        Resident result = residentService.getResidentById(1);
        assertThat(result).isSameAs(resident);
        verify(residentRepository).findById(1);
    }

    @Test
    void throwExceptionWhenResidentDoesNotExist() {
        when(residentRepository.findById(1)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> residentService.getResidentById(1)).isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Nie znaleziono mieszkańca o ID: 1");
        verify(residentRepository).findById(1);
    }

    @Test
    void createResidentWithoutPesel() {
        Resident resident = new Resident("Jan", "Kowalski");
        when(residentRepository.save(resident)).thenReturn(resident);

        Resident result = residentService.createResident(resident);
        assertThat(result).isSameAs(resident);
        assertThat(result.getPesel()).isNull();
        verify(residentRepository, never()).existsByPesel(anyString());
        verify(residentRepository).save(resident);
    }

    @Test
    void createResidentWhenPeselDoesNotExist() {
        Resident resident = new Resident("Jan","Kowalski","90010112345");
        when(residentRepository.existsByPesel("90010112345")).thenReturn(false);
        when(residentRepository.save(resident)).thenReturn(resident);

        Resident result = residentService.createResident(resident);
        assertThat(result).isSameAs(resident);
        assertThat(result.getPesel()).isEqualTo("90010112345");
        verify(residentRepository).existsByPesel("90010112345");
        verify(residentRepository).save(resident);
    }

    @Test
    void rejectResidentWhenPeselAlreadyExists() {
        Resident resident = new Resident("Jan","Kowalski","90010112345");
        when(residentRepository.existsByPesel("90010112345")).thenReturn(true);

        assertThatThrownBy(() -> residentService.createResident(resident)).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Mieszkaniec z podanym numerem PESEL już istnieje");
        verify(residentRepository).existsByPesel("90010112345");
        verify(residentRepository, never()).save(any(Resident.class));
    }

    @Test
    void archiveResident() {
        Resident resident = new Resident("Jan", "Kowalski");
        when(residentRepository.findById(1)).thenReturn(Optional.of(resident));
        when(residentRepository.save(resident)).thenReturn(resident);

        Resident result = residentService.archivedResident(1);
        assertThat(result).isSameAs(resident);
        assertThat(result.isArchived()).isTrue();
        verify(residentRepository).findById(1);
        verify(residentRepository).save(resident);
    }

    @Test
    void throwExceptionWhenArchivingNonexistentResident() {
        when(residentRepository.findById(1)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> residentService.archivedResident(1)).isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Nie znaleziono mieszkańca o ID: 1");
        verify(residentRepository).findById(1);
        verify(residentRepository, never()).save(any(Resident.class));
    }
}
