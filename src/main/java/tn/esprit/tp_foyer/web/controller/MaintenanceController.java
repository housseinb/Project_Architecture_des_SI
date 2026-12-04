package tn.esprit.tp_foyer.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tp_foyer.domain.Maintenance;
import tn.esprit.tp_foyer.service.IMaintenanceService;
import tn.esprit.tp_foyer.web.dto.MaintenanceDTO;
import tn.esprit.tp_foyer.web.dto.MaintenanceRechercheDTO;
import tn.esprit.tp_foyer.web.dto.MaintenanceResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/maintenances")
@RequiredArgsConstructor
@Tag(name = "Maintenances", description = "Gestion des maintenances")
public class MaintenanceController {
    private final IMaintenanceService maintenanceService;
    @GetMapping
    @Operation(summary = "Lister les maintenances")
    public List<MaintenanceResponseDTO> findAll() {
        return maintenanceService.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/vehicule/{idVehicule}")
    @Operation(summary = "Lister les maintenances d'un véhicule avec JPQL")
    public List<MaintenanceRechercheDTO> findMaintenancesByIdVehicule(
            @PathVariable Long idVehicule) {
        return maintenanceService.findMaintenancesByIdVehicule(idVehicule);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une maintenance")
    public MaintenanceResponseDTO findById(@PathVariable Long id) {
        return toDto(maintenanceService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une maintenance")
    public MaintenanceDTO create(
            @Valid @RequestBody MaintenanceDTO dto) {
        return maintenanceService.affecterMaintenanceAVehicule(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une maintenance")
    public MaintenanceResponseDTO update(@PathVariable Long id,
                                         @Valid @RequestBody MaintenanceDTO dto) {
        return toDto(maintenanceService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer une maintenance")
    public void deleteById(@PathVariable Long id) {
        maintenanceService.deleteById(id);
    }

    private MaintenanceResponseDTO toDto(Maintenance maintenance) {
        Long idVehicule = maintenance.getVehicule() != null
                ? maintenance.getVehicule().getIdVehicule()
                : null;

        return new MaintenanceResponseDTO(maintenance.getIdMaintenance(),
                maintenance.getDateDebut(), maintenance.getDateFin(),
                maintenance.getDescription(), idVehicule);
    }
}
