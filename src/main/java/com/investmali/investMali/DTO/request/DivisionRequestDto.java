package com.investmali.investMali.DTO.request;

import com.investmali.investMali.model.entreprise.TypeDivision;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DivisionRequestDto {
    
    @NotBlank(message = "Le code est obligatoire")
    @Size(max = 64, message = "Le code ne peut pas dépasser 64 caractères")
    private String code;
    
    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 255, message = "Le nom ne peut pas dépasser 255 caractères")
    private String nom;
    
    @NotNull(message = "Le type de division est obligatoire")
    private TypeDivision typeDivision;
    
    private String parentId;
    private String parentCode; // optionnel: pour lier le parent par son code
    
    // Constructors
    public DivisionRequestDto() {}
    
    public DivisionRequestDto(String code, String nom, TypeDivision typeDivision, String parentId) {
        this.code = code;
        this.nom = nom;
        this.typeDivision = typeDivision;
        this.parentId = parentId;
    }
    
    // Getters and Setters
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public TypeDivision getTypeDivision() {
        return typeDivision;
    }
    
    public void setTypeDivision(TypeDivision typeDivision) {
        this.typeDivision = typeDivision;
    }
    
    public String getParentId() {
        return parentId;
    }
    
    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public String getParentCode() {
        return parentCode;
    }

    public void setParentCode(String parentCode) {
        this.parentCode = parentCode;
    }
}
