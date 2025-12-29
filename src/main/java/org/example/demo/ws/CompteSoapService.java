package org.example.demo.ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import org.example.demo.entitise.Compte;
import org.example.demo.entitise.TypeCompte;
import org.example.demo.repositories.CompteRepository;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * Service web SOAP pour les opérations bancaires.
 * Exposé via Apache CXF avec intégration Spring.
 */
@Component
@WebService(serviceName = "GestionBancaireWS", targetNamespace = "http://banque.example.org/")
public class CompteSoapService {

    private final CompteRepository gestionComptes;

    public CompteSoapService(CompteRepository gestionComptes) {
        this.gestionComptes = gestionComptes;
    }

    /**
     * Récupère tous les comptes enregistrés.
     */
    @WebMethod(operationName = "listerComptes")
    public List<Compte> getComptes() {
        return gestionComptes.findAll();
    }

    /**
     * Recherche un compte par son numéro.
     */
    @WebMethod(operationName = "trouverCompte")
    public Compte getCompteById(@WebParam(name = "numero") Long numero) {
        return gestionComptes.findById(numero).orElse(null);
    }

    /**
     * Ouvre un nouveau compte bancaire.
     */
    @WebMethod(operationName = "ouvrirCompte")
    public Compte createCompte(
            @WebParam(name = "montantInitial") double montant,
            @WebParam(name = "categorie") TypeCompte categorie) {

        Compte nouveauCompte = Compte.builder()
                .solde(montant)
                .dateCreation(new Date())
                .type(categorie)
                .build();

        return gestionComptes.save(nouveauCompte);
    }

    /**
     * Ferme un compte existant.
     */
    @WebMethod(operationName = "fermerCompte")
    public boolean deleteCompte(@WebParam(name = "numero") Long numero) {
        Optional<Compte> compte = gestionComptes.findById(numero);

        if (compte.isPresent()) {
            gestionComptes.delete(compte.get());
            return true;
        }
        return false;
    }

    /**
     * Effectue un virement entre deux comptes.
     */
    @WebMethod(operationName = "effectuerVirement")
    public boolean virement(
            @WebParam(name = "source") Long source,
            @WebParam(name = "destination") Long destination,
            @WebParam(name = "montant") double montant) {

        if (montant <= 0)
            return false;

        Optional<Compte> compteSource = gestionComptes.findById(source);
        Optional<Compte> compteDestination = gestionComptes.findById(destination);

        if (compteSource.isPresent() && compteDestination.isPresent()) {
            Compte src = compteSource.get();
            Compte dest = compteDestination.get();

            if (src.getSolde() >= montant) {
                src.setSolde(src.getSolde() - montant);
                dest.setSolde(dest.getSolde() + montant);
                gestionComptes.saveAll(List.of(src, dest));
                return true;
            }
        }
        return false;
    }
}
