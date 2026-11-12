package pl.aleksandrow.migawka.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import pl.aleksandrow.migawka.dto.ResidentRequest;
import pl.aleksandrow.migawka.dto.ResidentResponse;
import pl.aleksandrow.migawka.model.Resident;
import pl.aleksandrow.migawka.service.ResidentService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/residents")
public class ResidentController {
    private final ResidentService residentService;

    public ResidentController(ResidentService residentService) {
        this.residentService = residentService;
    }

    @GetMapping
    public List<ResidentResponse> getAllResident() {
        return residentService.getAllResidents().stream().map(resident -> new ResidentResponse(
                resident.getResidentId(),
                resident.getFirstName(),
                resident.getLastName(),
                resident.getPesel(),
                resident.isArchived()
        )).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResidentResponse getResidentById(@PathVariable Integer id) {
        Resident resident = residentService.getResidentById(id);
        return new ResidentResponse(
            resident.getResidentId(),
            resident.getFirstName(),
            resident.getLastName(),
            resident.getPesel(),
            resident.isArchived()
        );
    }

//    @Valid informuje, że przed wykonaniem metody powinny zostać sprawdzone ograniczenia/wytyczne z ResidentRequest
    @PostMapping
    public ResidentResponse createResident(@Valid @RequestBody ResidentRequest request) {
        Resident resident = new Resident(
                request.getFirstName(),
                request.getLastName(),
                request.getPesel()
        );

        Resident saveResident = residentService.createResident(resident);
        return new ResidentResponse(
                saveResident.getResidentId(),
                saveResident.getFirstName(),
                saveResident.getLastName(),
                saveResident.getPesel(),
                saveResident.isArchived()
        );
    }

    @DeleteMapping("/{id}")
    public void archiveResident(@PathVariable Integer id) {
        residentService.archivedResident(id);
    }
}
