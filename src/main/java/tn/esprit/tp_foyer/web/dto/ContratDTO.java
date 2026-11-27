package tn.esprit.tp_foyer.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class ContratDTO {

    private final Long idContrat;
    private final LocalDate dateSignature;
    private final BigDecimal montantTotal;
    private final boolean valide;
    private final Long idReservation;
}
