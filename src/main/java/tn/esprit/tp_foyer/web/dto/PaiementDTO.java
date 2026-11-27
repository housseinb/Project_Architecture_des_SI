package tn.esprit.tp_foyer.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import tn.esprit.tp_foyer.domain.ModePaiement;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class PaiementDTO {

    private final Long idPaiement;
    private final BigDecimal montant;
    private final LocalDate datePaiement;
    private final ModePaiement modePaiement;
    private final Long idContrat;
}
