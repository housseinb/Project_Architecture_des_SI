package tn.esprit.tp_foyer.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tp_foyer.domain.Agence;
import tn.esprit.tp_foyer.domain.Vehicule;
import tn.esprit.tp_foyer.service.IVehiculeService;
import tn.esprit.tp_foyer.web.dto.VehiculeDTO;
import tn.esprit.tp_foyer.web.dto.VehiculeEquipementDTO;
import tn.esprit.tp_foyer.web.dto.VehiculeRechercheDTO;
import tn.esprit.tp_foyer.web.dto.VehiculeRequestDTO;

import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Véhicules", description = "Gestion des véhicules")
public class VehiculeController {
    private final IVehiculeService vehiculeService;
    @GetMapping
    @Operation(summary = "Lister les véhicules")
    public List<VehiculeDTO> findAll() {
        return vehiculeService.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    @GetMapping("/contrat/{idContrat}")
    @Operation(summary = "Lister les véhicules d'un contrat")
    public List<VehiculeRechercheDTO> findVehiculesByIdContrat(
            @PathVariable Long idContrat) {
        return vehiculeService.findVehiculesByIdContrat(idContrat);
    }

    @GetMapping("/maintenance/{idMaintenance}")
    @Operation(summary = "Lister les véhicules d'une maintenance avec JPQL")
    public List<VehiculeRechercheDTO> findVehiculesByIdMaintenance(
            @PathVariable Long idMaintenance) {
        return vehiculeService.findVehiculesByIdMaintenance(idMaintenance);
    }

    @GetMapping("/maintenance-sql/{idMaintenance}")
    @Operation(summary = "Lister les véhicules d'une maintenance avec SQL natif")
    public List<VehiculeRechercheDTO> findVehiculesByIdMaintenanceSql(
            @PathVariable Long idMaintenance) {
        return vehiculeService.findVehiculesByIdMaintenanceSql(idMaintenance);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un véhicule")
    public VehiculeDTO findById(@PathVariable Long id) {
        return toDto(vehiculeService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un véhicule")
    public VehiculeDTO create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return toDto(vehiculeService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule")
    public VehiculeDTO update(@PathVariable Long id,
                              @Valid @RequestBody VehiculeRequestDTO dto) {
        return toDto(vehiculeService.update(id, dto));
    }

    @PutMapping("/{idVehicule}/agence/{idAgence}")
    @Operation(summary = "Affecter un véhicule à une agence")
    public VehiculeDTO affecterVehiculeAAgence(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {
        Vehicule vehicule = vehiculeService.affecterVehiculeAAgence(idVehicule, idAgence);
        return toDto(vehicule);
    }

    @PutMapping("/equipements/affectation")
    @Operation(summary = "Affecter un équipement à un véhicule")
    public VehiculeEquipementDTO affecterEquipementAVehicule(
            @Valid @RequestBody VehiculeEquipementDTO dto) {
        return vehiculeService.affecterEquipementAVehicule(dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un véhicule")
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    private VehiculeDTO toDto(Vehicule vehicule) {
        Agence agence = vehicule.getAgence();
        Long idAgence = agence != null ? agence.getIdAgence() : null;

        return new VehiculeDTO(
                vehicule.getIdVehicule(),
                vehicule.getImmatriculation(),
                vehicule.getMarque(),
                vehicule.getModele(),
                vehicule.getCategorie(),
                vehicule.getTarifJournalier(),
                vehicule.getStatut(),
                idAgence);
    }
}
