package tn.esprit.tp_foyer.web.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.tp_foyer.domain.CategorieVehicule;
import tn.esprit.tp_foyer.domain.StatutVehicule;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class VehiculeRequestDTO {

    @NotBlank(message = "l'immatriculation est obligatoire")
    @Size(max = 20, message = "l'immatriculation ne doit pas dépasser 20 caractères")
    private String immatriculation;

    @NotBlank(message = "la marque est obligatoire")
    @Size(max = 50, message = "la marque ne doit pas dépasser 50 caractères")
    private String marque;

    @NotBlank(message = "le modèle est obligatoire")
    @Size(max = 50, message = "le modèle ne doit pas dépasser 50 caractères")
    private String modele;

    @NotNull(message = "la catégorie est obligatoire")
    private CategorieVehicule categorie;

    @NotNull(message = "le tarif journalier est obligatoire")
    @DecimalMin(value = "0.0", message = "le tarif journalier doit être positif ou nul")
    private BigDecimal tarifJournalier;

    @NotNull(message = "le statut est obligatoire")
    private StatutVehicule statut;

    @Positive(message = "l'identifiant de l'agence doit être positif")
    private Long idAgence;
}
