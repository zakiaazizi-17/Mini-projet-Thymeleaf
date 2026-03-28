package com.example.repositories;

import com.example.entities.Bail;
import com.example.entities.Bien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface BailRepository extends JpaRepository<Bail, Long> {
    List<Bail> findByStatut(String statut);
    List<Bail> findByDateDebutBetween(LocalDate debut, LocalDate fin);
    List<Bail> findByDateFinBetween(LocalDate debut, LocalDate fin);

    @Query("SELECT b FROM Bail b WHERE b.dateDebut <= :date AND (b.dateFin IS NULL OR b.dateFin >= :date)")
    List<Bail> findActiveBailsAtDate(@Param("date") LocalDate date);

    @Query("SELECT COUNT(b) FROM Bail b WHERE b.statut = 'Actif' AND b.bien = :bien")
    long countActiveBailsByBien(@Param("bien") Bien bien);
}