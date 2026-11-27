package tn.esprit.tp_foyer.service;

import tn.esprit.tp_foyer.domain.Employe;
import tn.esprit.tp_foyer.web.dto.EmployeRequestDTO;
import java.util.List;

public interface IEmployeService {
    Employe create(Employe employe);
    Employe create(EmployeRequestDTO dto);
    Employe findById(Long id);
    List<Employe> findAll();
    Employe update(Long id, Employe employe);
    Employe update(Long id, EmployeRequestDTO dto);
    void deleteById(Long id);
}
