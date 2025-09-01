package com.investmali.investMali.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.investmali.investMali.model.entreprise.Person;

@Repository
public interface PersonRepository extends JpaRepository<Person, String> {
    
    Optional<Person> findByEmail(String email);
    
    Optional<Person> findByTelephone(String telephone);
    
    boolean existsByEmail(String email);
    
    boolean existsByTelephone(String telephone);
}
