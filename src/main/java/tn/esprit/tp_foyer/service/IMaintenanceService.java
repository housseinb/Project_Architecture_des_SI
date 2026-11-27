package tn.esprit.tp_foyer.service;

import tn.esprit.tp_foyer.domain.Maintenance;
import tn.esprit.tp_foyer.web.dto.MaintenanceDTO;
import tn.esprit.tp_foyer.web.dto.MaintenanceRechercheDTO;

import java.util.List;

public interface IMaintenanceService {
    Maintenance create(Maintenance maintenance);
    Maintenance findById(Long id);
    List<Maintenance> findAll();
    List<MaintenanceRechercheDTO> findMaintenancesByIdVehicule(Long idVehicule);
    Maintenance update(Long id, Maintenance maintenance);
    Maintenance update(Long id, MaintenanceDTO dto);
    MaintenanceDTO affecterMaintenanceAVehicule(MaintenanceDTO dto);
    void deleteById(Long id);
}
