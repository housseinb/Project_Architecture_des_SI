package tn.esprit.tp_foyer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.tp_foyer.domain.Contrat;
import tn.esprit.tp_foyer.web.dto.ContratRechercheDTO;

import java.util.List;

public interface IContratRepository extends JpaRepository<Contrat, Long> {

    @Query("""
            SELECT new tn.esprit.tp_foyer.web.dto.ContratRechercheDTO(
                c.idContrat, c.dateSignature, c.montantTotal, c.valide
            )
            FROM Contrat c
            JOIN c.reservation r
            WHERE r.vehicule.idVehicule = :idVehicule
            """)
    List<ContratRechercheDTO> findContratsByIdVehicule(Long idVehicule);
}
