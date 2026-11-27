package tn.esprit.tp_foyer.web.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class ContratRequestDTO {

    @NotNull(message = "la date de signature est obligatoire")
    private LocalDate dateSignature;

    @NotNull(message = "le montant total est obligatoire")
    @DecimalMin(value = "0.0", message = "le montant total doit être positif ou nul")
    private BigDecimal montantTotal;

    private boolean valide;

    @NotNull(message = "l'identifiant de la réservation est obligatoire")
    @Positive(message = "l'identifiant de la réservation doit être positif")
    private Long idReservation;
}
