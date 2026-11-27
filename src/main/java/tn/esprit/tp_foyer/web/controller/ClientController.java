package tn.esprit.tp_foyer.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tp_foyer.domain.Client;
import tn.esprit.tp_foyer.service.IClientService;
import tn.esprit.tp_foyer.web.dto.ClientDTO;
import tn.esprit.tp_foyer.web.dto.ClientRequestDTO;

import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
@Tag(name = "Clients", description = "Gestion des clients")
public class ClientController {
    private final IClientService clientService;
    @GetMapping
    @Operation(summary = "Lister les clients")
    public List<ClientDTO> findAll() {
        return clientService.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un client")
    public ClientDTO findById(@PathVariable Long id) {
        return toDto(clientService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un client")
    public ClientDTO create(@Valid @RequestBody ClientRequestDTO dto) {
        return toDto(clientService.create(toEntity(dto)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un client")
    public ClientDTO update(@PathVariable Long id,
                            @Valid @RequestBody ClientRequestDTO dto) {
        return toDto(clientService.update(id, toEntity(dto)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un client")
    public void deleteById(@PathVariable Long id) {
        clientService.deleteById(id);
    }

    private ClientDTO toDto(Client client) {
        return new ClientDTO(client.getIdClient(), client.getNom(), client.getPrenom(),
                client.getEmail(), client.getTelephone(), client.getNumPermis(),
                client.getDateInscription());
    }

    private Client toEntity(ClientRequestDTO dto) {
        Client client = new Client();
        client.setNom(dto.getNom());
        client.setPrenom(dto.getPrenom());
        client.setEmail(dto.getEmail());
        client.setTelephone(dto.getTelephone());
        client.setNumPermis(dto.getNumPermis());
        client.setDateInscription(dto.getDateInscription());
        return client;
    }
}
