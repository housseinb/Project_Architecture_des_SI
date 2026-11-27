package tn.esprit.tp_foyer.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tp_foyer.domain.Agence;
import tn.esprit.tp_foyer.service.IAgenceService;
import tn.esprit.tp_foyer.web.dto.AgenceDTO;
import tn.esprit.tp_foyer.web.dto.AgenceRequestDTO;

import java.util.List;

@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
@Tag(name = "Agences", description = "Gestion des agences")
public class AgenceController {
    private final IAgenceService agenceService;
    @GetMapping
    @Operation(summary = "Lister les agences")
    public List<AgenceDTO> findAll() {
        return agenceService.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une agence")
    public AgenceDTO findById(@PathVariable Long id) {
        return toDto(agenceService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une agence")
    public AgenceDTO create(@Valid @RequestBody AgenceRequestDTO dto) {
        return toDto(agenceService.create(toEntity(dto)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une agence")
    public AgenceDTO update(@PathVariable Long id,
                            @Valid @RequestBody AgenceRequestDTO dto) {
        return toDto(agenceService.update(id, toEntity(dto)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer une agence")
    public void deleteById(@PathVariable Long id) {
        agenceService.deleteById(id);
    }

    private AgenceDTO toDto(Agence agence) {
        return new AgenceDTO(
                agence.getIdAgence(),
                agence.getNom(),
                agence.getVille(),
                agence.getAdresse(),
                agence.getTelephone());
    }

    private Agence toEntity(AgenceRequestDTO dto) {
        Agence agence = new Agence();
        agence.setNom(dto.getNom());
        agence.setVille(dto.getVille());
        agence.setAdresse(dto.getAdresse());
        agence.setTelephone(dto.getTelephone());
        return agence;
    }
}
