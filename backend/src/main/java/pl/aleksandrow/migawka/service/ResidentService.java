package pl.aleksandrow.migawka.service;

import org.springframework.stereotype.Service;
import pl.aleksandrow.migawka.dto.ResidentResponse;
import pl.aleksandrow.migawka.exception.ResourceNotFoundException;
import pl.aleksandrow.migawka.model.Resident;
import pl.aleksandrow.migawka.repository.ResidentRepository;

import java.util.List;

@Service
public class ResidentService {
    private final ResidentRepository residentRepository;


    public ResidentService(ResidentRepository residentRepository) {
        this.residentRepository = residentRepository;
    }

    public List<Resident> getAllResidents() {
        return residentRepository.findAllByArchivedFalse();
    }

    public Resident getResidentById(Integer id) {
        return residentRepository.findById(id) .orElseThrow(() ->
                new ResourceNotFoundException("Nie znaleziono mieszkańca o ID: " + id));
    }

    public Resident createResident(Resident resident) {
        if (resident.getPesel() != null && residentRepository.existsByPesel(resident.getPesel())) {
            throw new IllegalArgumentException("Mieszkaniec z podanym numerem PESEL już istnieje");
        }
        return residentRepository.save(resident);
    }

    public Resident archivedResident(Integer id) {
        Resident resident = getResidentById(id);
        resident.setArchived(true);
        return residentRepository.save(resident);
    }
}
