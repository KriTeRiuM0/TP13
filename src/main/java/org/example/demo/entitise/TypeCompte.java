package org.example.demo.entitise;

/**
 * Énumération des types de comptes bancaires.
 */
public enum TypeCompte {

    COURANT("Compte Courant"),
    EPARGNE("Compte Épargne"),
    DEBIT("Compte Débit"),
    CREDIT("Compte Crédit");

    private final String libelle;

    TypeCompte(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}
