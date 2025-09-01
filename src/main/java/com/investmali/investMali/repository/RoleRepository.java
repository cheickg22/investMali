package com.investmali.investMali.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.investmali.investMali.model.entreprise.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, String> {
    
}
