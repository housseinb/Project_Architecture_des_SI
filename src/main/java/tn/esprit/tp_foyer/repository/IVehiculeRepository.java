package tn.esprit.tp_foyer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.tp_foyer.domain.Vehicule;
import tn.esprit.tp_foyer.web.dto.VehiculeRechercheDTO;

import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    @Query("""
            SELECT DISTINCT new tn.esprit.tp_foyer.web.dto.VehiculeRechercheDTO(
                v.idVehicule, v.immatriculation, v.marque, v.modele,
                v.categorie, v.tarifJournalier, v.statut
            )
            FROM Vehicule v
            JOIN v.reservations r
            JOIN r.contrat c
            WHERE c.idContrat = :idContrat
            """)
    List<VehiculeRechercheDTO> findVehiculesByIdContrat(Long idContrat);

    @Query("""
            SELECT DISTINCT new tn.esprit.tp_foyer.web.dto.VehiculeRechercheDTO(
                v.idVehicule, v.immatriculation, v.marque, v.modele,
                v.categorie, v.tarifJournalier, v.statut
            )
            FROM Vehicule v
            JOIN v.maintenances m
            WHERE m.idMaintenance = :idMaintenance
            """)
    List<VehiculeRechercheDTO> findVehiculesByIdMaintenance(Long idMaintenance);
}
