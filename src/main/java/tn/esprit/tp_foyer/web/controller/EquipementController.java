package tn.esprit.tp_foyer.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tp_foyer.domain.Equipement;
import tn.esprit.tp_foyer.service.IEquipementService;
import tn.esprit.tp_foyer.web.dto.EquipementDTO;
import tn.esprit.tp_foyer.web.dto.EquipementRequestDTO;

import java.util.List;

@RestController
@RequestMapping("/equipements")
@RequiredArgsConstructor
@Tag(name = "Équipements", description = "Gestion des équipements")
public class EquipementController {
    private final IEquipementService equipementService;
    @GetMapping
    @Operation(summary = "Lister les équipements")
    public List<EquipementDTO> findAll() {
        return equipementService.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un équipement")
    public EquipementDTO findById(@PathVariable Long id) {
        return toDto(equipementService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un équipement")
    public EquipementDTO create(@Valid @RequestBody EquipementRequestDTO dto) {
        return toDto(equipementService.create(toEntity(dto)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un équipement")
    public EquipementDTO update(@PathVariable Long id,
                                @Valid @RequestBody EquipementRequestDTO dto) {
        return toDto(equipementService.update(id, toEntity(dto)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un équipement")
    public void deleteById(@PathVariable Long id) {
        equipementService.deleteById(id);
    }

    private EquipementDTO toDto(Equipement equipement) {
        return new EquipementDTO(equipement.getIdEquipement(), equipement.getLibelle());
    }

    private Equipement toEntity(EquipementRequestDTO dto) {
        Equipement equipement = new Equipement();
        equipement.setLibelle(dto.getLibelle());
        return equipement;
    }
}
