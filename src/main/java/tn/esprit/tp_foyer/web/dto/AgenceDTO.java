package tn.esprit.tp_foyer.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AgenceDTO {

    private final Long idAgence;
    private final String nom;
    private final String ville;
    private final String adresse;
    private final String telephone;
}
