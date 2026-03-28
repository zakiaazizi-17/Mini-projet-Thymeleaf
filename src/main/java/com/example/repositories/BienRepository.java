package com.example.repositories;

import com.example.entities.Bien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BienRepository extends JpaRepository<Bien, Long> {
    List<Bien> findByVille(String ville);
    List<Bien> findByType(String type);
    List<Bien> findByDisponible(boolean disponible);
    List<Bien> findByVilleAndTypeAndDisponible(String ville, String type, Boolean disponible);
    List<Bien> findByVilleAndDisponible(String ville, boolean disponible);
    List<Bien> findByTypeAndDisponible(String type, boolean disponible);
}