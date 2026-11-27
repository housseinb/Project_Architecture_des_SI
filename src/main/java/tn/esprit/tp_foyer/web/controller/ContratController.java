package tn.esprit.tp_foyer.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tp_foyer.domain.Contrat;
import tn.esprit.tp_foyer.service.IContratService;
import tn.esprit.tp_foyer.web.dto.ContratDTO;
import tn.esprit.tp_foyer.web.dto.ContratRechercheDTO;
import tn.esprit.tp_foyer.web.dto.ContratRequestDTO;

import java.util.List;

@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
@Tag(name = "Contrats", description = "Gestion des contrats de location")
public class ContratController {
    private final IContratService contratService;
    @GetMapping
    @Operation(summary = "Lister les contrats")
    public List<ContratDTO> findAll() {
        return contratService.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/vehicule/{idVehicule}")
    @Operation(summary = "Lister les contrats d'un véhicule")
    public List<ContratRechercheDTO> findContratsByIdVehicule(
            @PathVariable Long idVehicule) {
        return contratService.findContratsByIdVehicule(idVehicule);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un contrat")
    public ContratDTO findById(@PathVariable Long id) {
        return toDto(contratService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un contrat")
    public ContratDTO create(@Valid @RequestBody ContratRequestDTO dto) {
        return toDto(contratService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un contrat")
    public ContratDTO update(@PathVariable Long id,
                             @Valid @RequestBody ContratRequestDTO dto) {
        return toDto(contratService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un contrat")
    public void deleteById(@PathVariable Long id) {
        contratService.deleteById(id);
    }

    private ContratDTO toDto(Contrat contrat) {
        Long idReservation = contrat.getReservation() != null
                ? contrat.getReservation().getIdReservation()
                : null;

        return new ContratDTO(contrat.getIdContrat(), contrat.getDateSignature(),
                contrat.getMontantTotal(), contrat.isValide(), idReservation);
    }
}
