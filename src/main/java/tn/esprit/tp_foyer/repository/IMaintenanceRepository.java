package tn.esprit.tp_foyer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.tp_foyer.domain.Maintenance;
import tn.esprit.tp_foyer.web.dto.MaintenanceRechercheDTO;

import java.util.List;

public interface IMaintenanceRepository extends JpaRepository<Maintenance, Long> {

    @Query("""
            SELECT new tn.esprit.tp_foyer.web.dto.MaintenanceRechercheDTO(
                m.idMaintenance, m.dateDebut, m.dateFin, m.description
            )
            FROM Maintenance m
            WHERE m.vehicule.idVehicule = :idVehicule
            """)
    List<MaintenanceRechercheDTO> findMaintenancesByIdVehicule(Long idVehicule);
}
