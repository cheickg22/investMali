package com.investmali.investMali.model.entreprise;

import java.util.ArrayList;
import java.util.List;

import com.investmali.investMali.model.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "activites")
class Activites extends BaseEntity {

@Column(nullable = false, length = 200)
private String nom;


@Column(length = 100)
private String type;


@Column(length = 1000)
private String description;


@Column(name = "activite_secondaire", length = 200)
private String activiteSecond;


@OneToMany(mappedBy = "activite")
private List<Entreprise> entreprises = new ArrayList<>();

//Getters and Setters 
public String getNom() {return nom;}

public void setNom(String nom) {this.nom = nom;}

public String getType() {return type;}

public void setType(String type) {this.type = type;}

public String getDescription() {return description;}

public void setDescription(String description) {this.description = description;}

public String getActiviteSecond() {return activiteSecond;}

public void setActiviteSecond(String activiteSecond) {this.activiteSecond = activiteSecond;}

public List<Entreprise> getEntreprises() {return entreprises;}

public void setEntreprises(List<Entreprise> entreprises) {this.entreprises = entreprises;}



}
