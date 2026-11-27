package tn.esprit.tp_foyer.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class ClientRequestDTO {

    @NotBlank(message = "le nom est obligatoire")
    @Size(max = 50, message = "le nom ne doit pas dépasser 50 caractères")
    private String nom;

    @NotBlank(message = "le prénom est obligatoire")
    @Size(max = 50, message = "le prénom ne doit pas dépasser 50 caractères")
    private String prenom;

    @NotBlank(message = "l'e-mail est obligatoire")
    @Email(message = "l'e-mail est invalide")
    @Size(max = 100, message = "l'e-mail ne doit pas dépasser 100 caractères")
    private String email;

    @NotBlank(message = "le téléphone est obligatoire")
    @Size(max = 20, message = "le téléphone ne doit pas dépasser 20 caractères")
    private String telephone;

    @NotBlank(message = "le numéro de permis est obligatoire")
    @Size(max = 30, message = "le numéro de permis ne doit pas dépasser 30 caractères")
    private String numPermis;

    @NotNull(message = "la date d'inscription est obligatoire")
    private LocalDate dateInscription;
}
