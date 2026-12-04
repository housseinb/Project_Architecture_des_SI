package tn.esprit.tp_foyer.service;

import tn.esprit.tp_foyer.domain.Vehicule;
import tn.esprit.tp_foyer.web.dto.VehiculeEquipementDTO;
import tn.esprit.tp_foyer.web.dto.VehiculeRechercheDTO;
import tn.esprit.tp_foyer.web.dto.VehiculeRequestDTO;

import java.util.List;

public interface IVehiculeService {
    Vehicule create(Vehicule vehicule);
    Vehicule create(VehiculeRequestDTO dto);
    Vehicule findById(Long id);
    List<Vehicule> findAll();

    List<VehiculeRechercheDTO> findVehiculesByIdContrat(Long idContrat);

    List<VehiculeRechercheDTO> findVehiculesByIdMaintenance(Long idMaintenance);

    List<VehiculeRechercheDTO> findVehiculesByIdMaintenanceSql(Long idMaintenance);

    Vehicule update(Long id, Vehicule vehicule);
    Vehicule update(Long id, VehiculeRequestDTO dto);

    Vehicule affecterVehiculeAAgence(Long idVehicule, Long idAgence);

    VehiculeEquipementDTO affecterEquipementAVehicule(VehiculeEquipementDTO dto);

    void deleteById(Long id);
}
