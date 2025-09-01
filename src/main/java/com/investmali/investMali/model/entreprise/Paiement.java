package com.investmali.investMali.model.entreprise;

import java.math.BigDecimal;


import com.investmali.investMali.model.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "paiements")
class Paiement extends BaseEntity {
@Enumerated(EnumType.STRING)
private PaiementType paiementType;


@Column(nullable = false, precision = 18, scale = 2)
private BigDecimal montant;


@Enumerated(EnumType.STRING)
private StatutPaiement statut ;


@ManyToOne(optional = false, fetch = FetchType.LAZY)
@JoinColumn(name = "entreprise_id")
private Entreprise entreprise;


@ManyToOne(optional = false, fetch = FetchType.LAZY)
@JoinColumn(name = "personne_id")
private Person personne;

//Getters and Setters
public PaiementType getPaiementType() {return paiementType;}

public void setPaiementType(PaiementType paiementType) {this.paiementType = paiementType;}

public BigDecimal getMontant() {return montant;}

public void setMontant(BigDecimal montant) {this.montant = montant;}

public StatutPaiement getStatut() {return statut;}

public void setStatut(StatutPaiement statut) {this.statut = statut;}

public Entreprise getEntreprise() {return entreprise;}

public void setEntreprise(Entreprise entreprise) {this.entreprise = entreprise;}

public Person getPersonne() {return personne;}

public void setPersonne(Person personne) {this.personne = personne;}

}
