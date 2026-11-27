package tn.esprit.tp_foyer.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class ClientDTO {

    private final Long idClient;
    private final String nom;
    private final String prenom;
    private final String email;
    private final String telephone;
    private final String numPermis;
    private final LocalDate dateInscription;
}
