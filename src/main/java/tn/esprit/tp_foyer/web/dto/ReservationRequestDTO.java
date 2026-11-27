package tn.esprit.tp_foyer.web.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.tp_foyer.domain.StatutReservation;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class ReservationRequestDTO {

    @NotNull(message = "la date de début est obligatoire")
    private LocalDate dateDebut;

    @NotNull(message = "la date de fin est obligatoire")
    private LocalDate dateFin;

    @NotNull(message = "le statut est obligatoire")
    private StatutReservation statut;

    @NotNull(message = "l'identifiant du véhicule est obligatoire")
    @Positive(message = "l'identifiant du véhicule doit être positif")
    private Long idVehicule;

    @NotNull(message = "l'identifiant du client est obligatoire")
    @Positive(message = "l'identifiant du client doit être positif")
    private Long idClient;

    @AssertTrue(message = "la date de fin ne peut pas être antérieure à la date de début")
    public boolean isPeriodeValide() {
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }
}
