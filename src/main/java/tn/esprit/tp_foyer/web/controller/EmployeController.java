package tn.esprit.tp_foyer.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tp_foyer.domain.Employe;
import tn.esprit.tp_foyer.service.IEmployeService;
import tn.esprit.tp_foyer.web.dto.EmployeDTO;
import tn.esprit.tp_foyer.web.dto.EmployeRequestDTO;

import java.util.List;

@RestController
@RequestMapping("/employes")
@RequiredArgsConstructor
@Tag(name = "Employés", description = "Gestion des employés")
public class EmployeController {
    private final IEmployeService employeService;
    @GetMapping
    @Operation(summary = "Lister les employés")
    public List<EmployeDTO> findAll() {
        return employeService.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un employé")
    public EmployeDTO findById(@PathVariable Long id) {
        return toDto(employeService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un employé")
    public EmployeDTO create(@Valid @RequestBody EmployeRequestDTO dto) {
        return toDto(employeService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un employé")
    public EmployeDTO update(@PathVariable Long id,
                             @Valid @RequestBody EmployeRequestDTO dto) {
        return toDto(employeService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un employé")
    public void deleteById(@PathVariable Long id) {
        employeService.deleteById(id);
    }

    private EmployeDTO toDto(Employe employe) {
        Long idAgence = employe.getAgence() != null
                ? employe.getAgence().getIdAgence()
                : null;
        return new EmployeDTO(employe.getIdEmploye(), employe.getNom(),
                employe.getPrenom(), employe.getRole(), idAgence);
    }
}
