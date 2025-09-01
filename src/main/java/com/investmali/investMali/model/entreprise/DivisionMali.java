package com.investmali.investMali.model.entreprise;

import java.util.ArrayList;
import java.util.List;

import com.investmali.investMali.model.BaseEntity;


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
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "divisions_mali")
@AllArgsConstructor
@NoArgsConstructor
public class DivisionMali extends BaseEntity {

    @Column(length = 64, nullable = false, unique = true)
    private String code; // code administratif

    @Column(length = 255, nullable = false)
    private String nom; // nom de la division

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private TypeDivision typeDivision; // REGION, CERCLE, ARRONDISSEMENT, COMMUNE

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    @JsonIgnore
    private DivisionMali parent; // pour la hiérarchie


@OneToMany(mappedBy = "parent")
@JsonIgnore
private List<DivisionMali> enfants = new ArrayList<>();
//Getters and Setters
public String getCode() {return code;}

public void setCode(String code) {this.code = code;}

public String getNom() {return nom;}

public void setNom(String nom) {this.nom = nom;}

public TypeDivision getTypeDivision() {return typeDivision;}

public void setTypeDivision(TypeDivision typeDivision) {this.typeDivision = typeDivision;}

public DivisionMali getParent() {return parent;}

public void setParent(DivisionMali parent) {this.parent = parent;}

public List<DivisionMali> getEnfants() {return enfants;}

public void setEnfants(List<DivisionMali> enfants) {this.enfants = enfants;}

}