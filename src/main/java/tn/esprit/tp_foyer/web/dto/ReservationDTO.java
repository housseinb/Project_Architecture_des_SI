package tn.esprit.tp_foyer.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import tn.esprit.tp_foyer.domain.StatutReservation;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class ReservationDTO {

    private final Long idReservation;
    private final LocalDate dateDebut;
    private final LocalDate dateFin;
    private final StatutReservation statut;
    private final Long idVehicule;
    private final Long idClient;
}
