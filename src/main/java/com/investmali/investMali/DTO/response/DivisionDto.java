package com.investmali.investMali.DTO.response;

import java.util.List;

import com.investmali.investMali.model.entreprise.TypeDivision;

public class DivisionDto {
    
    private String id;
    private String code;
    private String nom;
    private TypeDivision typeDivision;
    private String parentId;
    private String parentNom;
    private List<DivisionDto> enfants;
    
    // Constructors
    public DivisionDto() {}
    
    public DivisionDto(String id, String code, String nom, TypeDivision typeDivision, String parentId, String parentNom) {
        this.id = id;
        this.code = code;
        this.nom = nom;
        this.typeDivision = typeDivision;
        this.parentId = parentId;
        this.parentNom = parentNom;
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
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
    
    public String getParentNom() {
        return parentNom;
    }
    
    public void setParentNom(String parentNom) {
        this.parentNom = parentNom;
    }
    
    public List<DivisionDto> getEnfants() {
        return enfants;
    }
    
    public void setEnfants(List<DivisionDto> enfants) {
        this.enfants = enfants;
    }
}
