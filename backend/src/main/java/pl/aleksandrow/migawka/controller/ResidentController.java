package pl.aleksandrow.migawka.controller;

import org.springframework.web.bind.annotation.*;
import pl.aleksandrow.migawka.dto.ResidentRequest;
import pl.aleksandrow.migawka.model.Resident;
import pl.aleksandrow.migawka.service.ResidentService;

import java.util.List;

@RestController
@RequestMapping("/api/residents")
public class ResidentController {
    private final ResidentService residentService;

    public ResidentController(ResidentService residentService) {
        this.residentService = residentService;
    }

    @GetMapping
    public List<Resident> getAllResident() {
        return residentService.getAllResidents();
    }

    @GetMapping("/{id}")
    public Resident getResidentById(@PathVariable Integer id) {
        return residentService.getResidentById(id);
    }

    @PostMapping
    public Resident createResident(@RequestBody ResidentRequest request) {
        Resident resident = new Resident(
                request.getFirstName(),
                request.getLastName(),
                request.getPesel()
        );

        return residentService.createResident(resident);
    }
}
