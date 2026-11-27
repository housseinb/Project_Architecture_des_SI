package tn.esprit.tp_foyer.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import tn.esprit.tp_foyer.domain.CategorieVehicule;
import tn.esprit.tp_foyer.domain.StatutVehicule;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class VehiculeDTO {

    private final Long idVehicule;
    private final String immatriculation;
    private final String marque;
    private final String modele;
    private final CategorieVehicule categorie;
    private final BigDecimal tarifJournalier;
    private final StatutVehicule statut;
    private final Long idAgence;
}
