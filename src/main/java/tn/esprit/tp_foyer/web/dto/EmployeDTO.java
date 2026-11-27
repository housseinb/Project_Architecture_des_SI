package tn.esprit.tp_foyer.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import tn.esprit.tp_foyer.domain.RoleEmploye;

@Getter
@AllArgsConstructor
public class EmployeDTO {

    private final Long idEmploye;
    private final String nom;
    private final String prenom;
    private final RoleEmploye role;
    private final Long idAgence;
}
