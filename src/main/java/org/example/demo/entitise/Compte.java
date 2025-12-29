package org.example.demo.entitise;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.*;
import lombok.*;

import java.util.Date;

/**
 * Entité représentant un compte bancaire pour le service SOAP.
 */
@Entity
@Table(name = "tbl_comptes_soap")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@XmlRootElement(name = "compteBancaire")
@XmlAccessorType(XmlAccessType.FIELD)
public class Compte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "numero_compte")
    @XmlElement(name = "numeroCompte")
    private Long id;

    @Column(name = "montant_solde", nullable = false)
    @XmlElement(name = "montantActuel")
    private double solde;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "date_ouverture")
    @XmlElement(name = "dateOuverture")
    private Date dateCreation;

    @Enumerated(EnumType.STRING)
    @Column(name = "categorie", length = 20)
    @XmlElement(name = "categorieCompte")
    private TypeCompte type;

    // Méthodes métier
    public boolean peutDebiter(double montant) {
        return this.solde >= montant && montant > 0;
    }

    public void effectuerCredit(double montant) {
        if (montant > 0) {
            this.solde += montant;
        }
    }

    public boolean effectuerDebit(double montant) {
        if (peutDebiter(montant)) {
            this.solde -= montant;
            return true;
        }
        return false;
    }

    public String obtenirResume() {
        return String.format("Compte[%d] - %s: %.2f MAD", id, type, solde);
    }
}
