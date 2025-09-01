package com.investmali.investMali.model.entreprise;

import java.util.ArrayList;
import java.util.List;

import com.investmali.investMali.model.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "roles")
public class Role extends BaseEntity {

@Column(nullable = false, unique = true, length = 100)
private String nom;


@OneToMany(mappedBy = "role")
@JsonIgnore
private List<Person> personnes = new ArrayList<>();

//Getters and Setters
public String getNom() {return nom;}

public void setNom(String nom) {this.nom = nom;}

public List<Person> getPersonnes() {return personnes;}

public void setPersonnes(List<Person> personnes) {this.personnes = personnes;}


}
