package tn.esprit.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.domain.StatutReservation;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autolocapi.dto.ClientTopReservationsDTO;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    /** Réservations d'un statut donné dont la date de fin est strictement avant la date fournie */
    List<Reservation> findByStatutAndDateFinBefore(StatutReservation statut, LocalDate date);
    // A2 - keyword : client + véhicule + dateFin entre deux dates, tri dateFin décroissant
    List<Reservation> findByClientIdClientAndVehiculeIdVehiculeAndDateFinBetweenOrderByDateFinDesc(
            Long idClient, Long idVehicule, LocalDate debut, LocalDate fin);

    // B4 - JPQL : top clients par nombre de réservations (limité via Pageable)
    @Query("""
        SELECT new tn.esprit.autolocapi.dto.ClientTopReservationsDTO(c.idClient, c.nom, c.prenom, COUNT(r))
        FROM Reservation r JOIN r.client c
        GROUP BY c.idClient, c.nom, c.prenom
        ORDER BY COUNT(r) DESC, c.nom ASC
        """)
    List<ClientTopReservationsDTO> findTopClients(Pageable pageable);
}