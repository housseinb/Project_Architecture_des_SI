package tn.esprit.tp_foyer.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.tp_foyer.domain.Paiement;
import tn.esprit.tp_foyer.service.IPaiementService;
import tn.esprit.tp_foyer.web.dto.PaiementDTO;

import java.util.List;

@RestController
@RequestMapping("/paiements")
@RequiredArgsConstructor
@Tag(name = "Paiements", description = "Consultation des paiements")
public class PaiementController {
    private final IPaiementService paiementService;
    @GetMapping
    @Operation(summary = "Lister les paiements")
    public List<PaiementDTO> findAll() {
        return paiementService.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un paiement")
    public PaiementDTO findById(@PathVariable Long id) {
        return toDto(paiementService.findById(id));
    }

    private PaiementDTO toDto(Paiement paiement) {
        Long idContrat = paiement.getContrat() != null
                ? paiement.getContrat().getIdContrat()
                : null;

        return new PaiementDTO(paiement.getIdPaiement(), paiement.getMontant(),
                paiement.getDatePaiement(), paiement.getModePaiement(), idContrat);
    }
}
