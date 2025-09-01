package com.investmali.investMali.model.entreprise;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

import com.investmali.investMali.model.BaseEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "personnes")
public class Person extends BaseEntity {

@Column(nullable = false, length = 150)
private String nom;


@Column(nullable = false, length = 150)
private String prenom;


@Column(nullable = false, unique = true, length = 180)
private String email;


@Column(length = 15, unique = true)
private String telephone;


@Enumerated(EnumType.STRING)
private Sexe sexe;


@Enumerated(EnumType.STRING)
private TypePersonne typePersonne;


@Enumerated(EnumType.STRING)
private Nationalite nationalite;


@Column(name = "numero_piece", length = 64)
private String numeroPiece;


@Lob 
@Column(columnDefinition = "LONGBLOB")
private byte[] photoPiece;


// Adresse embarquée pour Personne
@Embedded
private Adresse adresse;


@ManyToOne(optional = false, fetch = FetchType.LAZY)
@JoinColumn(name = "role_id")
private Role role;


@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "entreprise_id")
private Entreprise entreprise;


@OneToMany(mappedBy = "personne", cascade = CascadeType.ALL)
private List<Paiement> paiements = new ArrayList<>();

//Getters and Setters
public String getNom() {return nom;}

public void setNom(String nom) {this.nom = nom;}

public String getPrenom() {return prenom;}

public void setPrenom(String prenom) {this.prenom = prenom;}

public String getEmail() {return email;}

public void setEmail(String email) {this.email = email;}

public String getTelephone() {return telephone;}

public void setTelephone(String telephone) {this.telephone = telephone;}

public Sexe getSexe() {return sexe;}

public void setSexe(Sexe sexe) {this.sexe = sexe;}

public TypePersonne getTypePersonne() {return typePersonne;}

public void setTypePersonne(TypePersonne typePersonne) {this.typePersonne = typePersonne;}

public Nationalite getNationalite() {return nationalite;}

public void setNationalite(Nationalite nationalite) {this.nationalite = nationalite;}

public String getNumeroPiece() {return numeroPiece;}

public void setNumeroPiece(String numeroPiece) {this.numeroPiece = numeroPiece;}

public byte[] getPhotoPiece() {return photoPiece;}

public void setPhotoPiece(byte[] photoPiece) {this.photoPiece = photoPiece;}

public Adresse getAdresse() {return adresse;}

public void setAdresse(Adresse adresse) {this.adresse = adresse;}

public Role getRole() {return role;}

public void setRole(Role role) {this.role = role;}

public Entreprise getEntreprise() {return entreprise;}

public void setEntreprise(Entreprise entreprise) {this.entreprise = entreprise;}

public List<Paiement> getPaiements() {return paiements;}

public void setPaiements(List<Paiement> paiements) {this.paiements = paiements;}

}
