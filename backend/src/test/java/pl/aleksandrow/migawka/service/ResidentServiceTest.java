package pl.aleksandrow.migawka.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.aleksandrow.migawka.model.Resident;
import pl.aleksandrow.migawka.repository.ResidentRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ResidentServiceTest {
    @Mock
    private ResidentRepository residentRepository;

    @InjectMocks
    private ResidentService residentService;

    @Test
    void returnAllActiveResidents() {
        Resident resident = new Resident("Jan", "Kowalski", "123456789");
        when(residentRepository.findAllByArchivedFalse()).thenReturn(List.of(resident));
        List<Resident> result = residentService.getAllResidents();

        assertEquals(1, result.size());
        assertEquals("Jan", result.get(0).getFirstName());
        verify(residentRepository).findAllByArchivedFalse();
    }
}
