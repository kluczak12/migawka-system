package pl.aleksandrow.migawka.service;

import org.springframework.stereotype.Service;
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
        return residentRepository.findAll();
    }

    public Resident getResidentById(Integer id) {
        return residentRepository.findById(id) .orElseThrow(() ->
                new RuntimeException("Nie znaleziono mieszkańca o ID: " + id));
    }

    public Resident createResident(Resident resident) {
        return residentRepository.save(resident);
    }
}
