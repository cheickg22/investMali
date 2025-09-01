package com.investmali.investMali.DTO.request;

import com.investmali.investMali.model.entreprise.Nationalite;
import com.investmali.investMali.model.entreprise.Sexe;
import com.investmali.investMali.model.entreprise.TypePersonne;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class PersonRequestDto {
    
    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 150, message = "Le nom ne peut pas dépasser 150 caractères")
    private String nom;
    
    @NotBlank(message = "Le prénom est obligatoire")
    @Size(max = 150, message = "Le prénom ne peut pas dépasser 150 caractères")
    private String prenom;
    
    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "Format d'email invalide")
    @Size(max = 180, message = "L'email ne peut pas dépasser 180 caractères")
    private String email;
    
    @Pattern(regexp = "^[+]?[0-9]{8,15}$", message = "Format de téléphone invalide")
    @Size(max = 15, message = "Le téléphone ne peut pas dépasser 15 caractères")
    private String telephone;
    
    @NotNull(message = "Le sexe est obligatoire")
    private Sexe sexe;
    
    @NotNull(message = "Le type de personne est obligatoire")
    private TypePersonne typePersonne;
    
    @NotNull(message = "La nationalité est obligatoire")
    private Nationalite nationalite;
    
    @Size(max = 64, message = "Le numéro de pièce ne peut pas dépasser 64 caractères")
    private String numeroPiece;
    
    private String roleId;
    private String entrepriseId;
    
    // Adresse
    private String regionId;
    private String cercleId;
    private String arrondissementId;
    private String communeId;
    private String localite;
    
    // Constructors
    public PersonRequestDto() {}
    
    // Getters and Setters
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getTelephone() {
        return telephone;
    }
    
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    
    public Sexe getSexe() {
        return sexe;
    }
    
    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }
    
    public TypePersonne getTypePersonne() {
        return typePersonne;
    }
    
    public void setTypePersonne(TypePersonne typePersonne) {
        this.typePersonne = typePersonne;
    }
    
    public Nationalite getNationalite() {
        return nationalite;
    }
    
    public void setNationalite(Nationalite nationalite) {
        this.nationalite = nationalite;
    }
    
    public String getNumeroPiece() {
        return numeroPiece;
    }
    
    public void setNumeroPiece(String numeroPiece) {
        this.numeroPiece = numeroPiece;
    }
    
    public String getRoleId() {
        return roleId;
    }
    
    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }
    
    public String getEntrepriseId() {
        return entrepriseId;
    }
    
    public void setEntrepriseId(String entrepriseId) {
        this.entrepriseId = entrepriseId;
    }
    
    public String getRegionId() {
        return regionId;
    }
    
    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }
    
    public String getCercleId() {
        return cercleId;
    }
    
    public void setCercleId(String cercleId) {
        this.cercleId = cercleId;
    }
    
    public String getArrondissementId() {
        return arrondissementId;
    }
    
    public void setArrondissementId(String arrondissementId) {
        this.arrondissementId = arrondissementId;
    }
    
    public String getCommuneId() {
        return communeId;
    }
    
    public void setCommuneId(String communeId) {
        this.communeId = communeId;
    }
    
    public String getLocalite() {
        return localite;
    }
    
    public void setLocalite(String localite) {
        this.localite = localite;
    }
}
