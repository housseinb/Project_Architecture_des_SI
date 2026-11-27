package tn.esprit.tp_foyer.service;

import tn.esprit.tp_foyer.domain.Contrat;
import tn.esprit.tp_foyer.web.dto.ContratRechercheDTO;
import tn.esprit.tp_foyer.web.dto.ContratRequestDTO;
import java.util.List;

public interface IContratService {
    Contrat create(Contrat contrat);
    Contrat create(ContratRequestDTO dto);
    Contrat findById(Long id);
    List<Contrat> findAll();
    List<ContratRechercheDTO> findContratsByIdVehicule(Long idVehicule);
    Contrat update(Long id, Contrat contrat);
    Contrat update(Long id, ContratRequestDTO dto);
    void deleteById(Long id);
}
