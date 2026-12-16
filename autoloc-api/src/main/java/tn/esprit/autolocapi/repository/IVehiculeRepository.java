package tn.esprit.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapi.domain.Vehicule;

import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    Optional<Vehicule> findByImmatriculationIgnoreCase(String immatriculation);
    // B1 - JPQL : véhicules disponibles (ville, catégorie, période) sans réservation chevauchante
    @Query("""
        SELECT v FROM Vehicule v
        WHERE LOWER(v.agence.ville) = LOWER(:ville)
          AND v.categorie = :categorie
          AND v.statut <> tn.esprit.autolocapi.domain.StatutVehicule.MAINTENANCE
          AND NOT EXISTS (
                SELECT r FROM Reservation r
                WHERE r.vehicule = v
                  AND r.statut <> tn.esprit.autolocapi.domain.StatutReservation.ANNULEE
                  AND r.dateDebut <= :dateFin
                  AND r.dateFin >= :dateDebut)
        """)
    List<Vehicule> findVehiculesDisponibles(@Param("ville") String ville,
                                            @Param("categorie") CategorieVehicule categorie,
                                            @Param("dateDebut") LocalDate dateDebut,
                                            @Param("dateFin") LocalDate dateFin);
}
