package com.example.repositories;

import com.example.entities.Locataire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface LocataireRepository extends JpaRepository<Locataire, Long> {
    Optional<Locataire> findByCin(String cin);
}