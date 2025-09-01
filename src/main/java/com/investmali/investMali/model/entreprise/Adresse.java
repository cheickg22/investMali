package com.investmali.investMali.model.entreprise;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Embeddable
public class Adresse {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "region_id")
    private DivisionMali region; // type = REGION

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cercle_id")
    private DivisionMali cercle; // type = CERCLE

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "arrondissement_id")
    private DivisionMali arrondissement; // type = ARRONDISSEMENT (optionnel)

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "commune_id")
    private DivisionMali commune; // type = COMMUNE

    @Column(name = "localite", length = 150)
    private String localite; // quartier / village / secteur

    public DivisionMali getRegion() {return region;}

    public void setRegion(DivisionMali region) {this.region = region;}

    public DivisionMali getCercle() {return cercle;}

    public void setCercle(DivisionMali cercle) {this.cercle = cercle;}

    public DivisionMali getArrondissement() {return arrondissement;}

    public void setArrondissement(DivisionMali arrondissement) {this.arrondissement = arrondissement;}

    public DivisionMali getCommune() {return commune;}

    public void setCommune(DivisionMali commune) {this.commune = commune;}

    public String getLocalite() {return localite;}

    public void setLocalite(String localite) {this.localite = localite;}
}
