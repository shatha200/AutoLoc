package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.dto.AgenceDTO;
import tn.esprit.autolocapi.dto.ChiffreAffairesAgenceDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IAgenceService {
    AgenceDTO create(AgenceDTO agenceDTO);
    AgenceDTO findById(Long id);
    List<AgenceDTO> findAll();
    AgenceDTO update(Long id, AgenceDTO agenceDTO);
    void deleteById(Long id);
    List<AgenceDTO> findAgencesAvecContratSuperieurA(BigDecimal montant);
    List<ChiffreAffairesAgenceDTO> chiffreAffairesParAgence();
}
