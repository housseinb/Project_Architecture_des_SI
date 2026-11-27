package tn.esprit.tp_foyer.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class MaintenanceResponseDTO {

    private final Long idMaintenance;
    private final LocalDate dateDebut;
    private final LocalDate dateFin;
    private final String description;
    private final Long idVehicule;
}
