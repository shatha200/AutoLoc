package tn.esprit.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapi.domain.Agence;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autolocapi.dto.ChiffreAffairesAgenceDTO;
import java.math.BigDecimal;
import java.util.List;
public interface IAgenceRepository extends JpaRepository<Agence, Long> {
    // A3 - keyword : agences ayant un contrat > montant (navigation vehicules > reservations > contrat)
    List<Agence> findDistinctByVehiculesReservationsContratMontantTotalGreaterThan(BigDecimal montant);

    // B2 - JPQL : chiffre d'affaires par agence
    @Query("""
        SELECT new tn.esprit.autolocapi.dto.ChiffreAffairesAgenceDTO(a.idAgence, a.nom, SUM(c.montantTotal))
        FROM Contrat c
        JOIN c.reservation r
        JOIN r.vehicule v
        JOIN v.agence a
        GROUP BY a.idAgence, a.nom
        ORDER BY SUM(c.montantTotal) DESC
        """)
    List<ChiffreAffairesAgenceDTO> chiffreAffairesParAgence();
}
