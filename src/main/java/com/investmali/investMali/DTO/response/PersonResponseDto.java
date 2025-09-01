package com.investmali.investMali.DTO.response;

import com.investmali.investMali.model.entreprise.Nationalite;
import com.investmali.investMali.model.entreprise.Sexe;
import com.investmali.investMali.model.entreprise.TypePersonne;

public class PersonResponseDto {
    private String id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private Sexe sexe;
    private TypePersonne typePersonne;
    private Nationalite nationalite;
    private String numeroPiece;

    private String roleId;
    private String roleNom;
    private String entrepriseId;
    private String entrepriseNom;

    // Adresse (IDs uniquement pour éviter la lazy init)
    private String regionId;
    private String regionNom;
    private String cercleId;
    private String cercleNom;
    private String arrondissementId;
    private String arrondissementNom;
    private String communeId;
    private String communeNom;
    private String localite;

    public PersonResponseDto() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public Sexe getSexe() { return sexe; }
    public void setSexe(Sexe sexe) { this.sexe = sexe; }

    public TypePersonne getTypePersonne() { return typePersonne; }
    public void setTypePersonne(TypePersonne typePersonne) { this.typePersonne = typePersonne; }

    public Nationalite getNationalite() { return nationalite; }
    public void setNationalite(Nationalite nationalite) { this.nationalite = nationalite; }

    public String getNumeroPiece() { return numeroPiece; }
    public void setNumeroPiece(String numeroPiece) { this.numeroPiece = numeroPiece; }

    public String getRoleId() { return roleId; }
    public void setRoleId(String roleId) { this.roleId = roleId; }
    public String getRoleNom() { return roleNom; }
    public void setRoleNom(String roleNom) { this.roleNom = roleNom; }

    public String getEntrepriseId() { return entrepriseId; }
    public void setEntrepriseId(String entrepriseId) { this.entrepriseId = entrepriseId; }
    public String getEntrepriseNom() { return entrepriseNom; }
    public void setEntrepriseNom(String entrepriseNom) { this.entrepriseNom = entrepriseNom; }

    public String getRegionId() { return regionId; }
    public void setRegionId(String regionId) { this.regionId = regionId; }
    public String getRegionNom() { return regionNom; }
    public void setRegionNom(String regionNom) { this.regionNom = regionNom; }

    public String getCercleId() { return cercleId; }
    public void setCercleId(String cercleId) { this.cercleId = cercleId; }
    public String getCercleNom() { return cercleNom; }
    public void setCercleNom(String cercleNom) { this.cercleNom = cercleNom; }

    public String getArrondissementId() { return arrondissementId; }
    public void setArrondissementId(String arrondissementId) { this.arrondissementId = arrondissementId; }
    public String getArrondissementNom() { return arrondissementNom; }
    public void setArrondissementNom(String arrondissementNom) { this.arrondissementNom = arrondissementNom; }

    public String getCommuneId() { return communeId; }
    public void setCommuneId(String communeId) { this.communeId = communeId; }
    public String getCommuneNom() { return communeNom; }
    public void setCommuneNom(String communeNom) { this.communeNom = communeNom; }

    public String getLocalite() { return localite; }
    public void setLocalite(String localite) { this.localite = localite; }
}
