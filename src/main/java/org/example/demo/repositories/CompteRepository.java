package org.example.demo.repositories;

import org.example.demo.entitise.Compte;
import org.example.demo.entitise.TypeCompte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour les opérations sur les comptes SOAP.
 */
@Repository
public interface CompteRepository extends JpaRepository<Compte, Long> {

    // Recherche par type
    List<Compte> findByType(TypeCompte categorie);

    // Comptes avec solde positif
    List<Compte> findBySoldeGreaterThan(double seuil);

    // Somme des soldes
    @Query("SELECT COALESCE(SUM(c.solde), 0) FROM Compte c")
    double calculerSommeSoldes();

    // Compter par type
    long countByType(TypeCompte type);
}
