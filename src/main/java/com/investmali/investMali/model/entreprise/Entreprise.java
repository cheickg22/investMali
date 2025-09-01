package com.investmali.investMali.model.entreprise;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.investmali.investMali.model.BaseEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "entreprises")
public class Entreprise extends BaseEntity {

@Column(nullable = false, length = 200)
private String nom;


@Enumerated(EnumType.STRING)
private TypeEntreprise type;


@Enumerated(EnumType.STRING)
private SocieteJuridiction societe;


@Column(name = "numero_rccm", length = 64)
private String numeroRccm;


@Column(name = "date_rc")
private LocalDate dateRC;


@Column(name = "numero_nina", length = 64)
private String numNina;


@Column(name = "date_nina")
private LocalDate dateNina;

@Column(name = "capital")
private BigDecimal   capital;


@Column(length = 64)
private String numero;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "activite_id")
private Activites activite;


@OneToMany(mappedBy = "entreprise", cascade = CascadeType.ALL)
private List<Person> personnes = new ArrayList<>();


@OneToMany(mappedBy = "entreprise", cascade = CascadeType.ALL)
private List<Paiement> paiements = new ArrayList<>();

//Getters and Setters
public String getNom() {return nom;}

public void setNom(String nom) {this.nom = nom;}

public TypeEntreprise getType() {return type;}

public void setType(TypeEntreprise type) {this.type = type;}

public SocieteJuridiction getSociete() {return societe;}

public void setSociete(SocieteJuridiction societe) {this.societe = societe;}

public String getNumeroRccm() {return numeroRccm;}

public void setNumeroRccm(String numeroRccm) {this.numeroRccm = numeroRccm;}

public LocalDate getDateRC() {return dateRC;}

public void setDateRC(LocalDate dateRC) {this.dateRC = dateRC;}

public String getNumNina() {return numNina;}

public void setNumNina(String numNina) {this.numNina = numNina;}

public LocalDate getDateNina() {return dateNina;}

public void setDateNina(LocalDate dateNina) {this.dateNina = dateNina;}

public BigDecimal getCapital() {return capital;}

public void setCapital(BigDecimal capital) {this.capital = capital;}

public String getNumero() {return numero;}

public void setNumero(String numero) {this.numero = numero;}


}
