package com.investmali.investMali.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.investmali.investMali.model.entreprise.Entreprise;

@Repository
public interface EntrepriseRepository extends JpaRepository<Entreprise, String> {
    
}
