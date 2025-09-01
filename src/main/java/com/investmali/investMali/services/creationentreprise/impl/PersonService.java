package com.investmali.investMali.services.creationentreprise.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.investmali.investMali.DTO.request.PersonRequestDto;
import com.investmali.investMali.model.entreprise.Adresse;
import com.investmali.investMali.model.entreprise.DivisionMali;
import com.investmali.investMali.model.entreprise.Entreprise;
import com.investmali.investMali.model.entreprise.Person;
import com.investmali.investMali.model.entreprise.Role;
import com.investmali.investMali.repository.DivisionMaliRepository;
import com.investmali.investMali.repository.EntrepriseRepository;
import com.investmali.investMali.repository.PersonRepository;
import com.investmali.investMali.repository.RoleRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PersonService {
    private final PersonRepository personRepository;
    private final RoleRepository roleRepository;
    private final EntrepriseRepository entrepriseRepository;
    private final DivisionMaliRepository divisionRepository;

    public Person createPerson(PersonRequestDto request) {
        // Validation des données uniques
        if (personRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Une personne avec cet email existe déjà");
        }
        
        if (request.getTelephone() != null && personRepository.existsByTelephone(request.getTelephone())) {
            throw new IllegalArgumentException("Une personne avec ce téléphone existe déjà");
        }

        Person person = new Person();
        person.setNom(request.getNom());
        person.setPrenom(request.getPrenom());
        person.setEmail(request.getEmail());
        person.setTelephone(request.getTelephone());
        person.setSexe(request.getSexe());
        person.setTypePersonne(request.getTypePersonne());
        person.setNationalite(request.getNationalite());
        person.setNumeroPiece(request.getNumeroPiece());

        // Gestion du rôle
        if (request.getRoleId() != null) {
            Optional<Role> role = roleRepository.findById(request.getRoleId());
            if (role.isPresent()) {
                person.setRole(role.get());
            } else {
                throw new IllegalArgumentException("Rôle introuvable avec l'ID: " + request.getRoleId());
            }
        }

        // Gestion de l'entreprise
        if (request.getEntrepriseId() != null) {
            Optional<Entreprise> entreprise = entrepriseRepository.findById(request.getEntrepriseId());
            if (entreprise.isPresent()) {
                person.setEntreprise(entreprise.get());
            } else {
                throw new IllegalArgumentException("Entreprise introuvable avec l'ID: " + request.getEntrepriseId());
            }
        }

        // Gestion de l'adresse
        if (request.getRegionId() != null || request.getCercleId() != null || 
            request.getCommuneId() != null || request.getLocalite() != null) {
            
            Adresse adresse = new Adresse();
            
            if (request.getRegionId() != null) {
                Optional<DivisionMali> region = divisionRepository.findById(request.getRegionId());
                region.ifPresent(adresse::setRegion);
            }
            
            if (request.getCercleId() != null) {
                Optional<DivisionMali> cercle = divisionRepository.findById(request.getCercleId());
                cercle.ifPresent(adresse::setCercle);
            }
            
            if (request.getArrondissementId() != null) {
                Optional<DivisionMali> arrondissement = divisionRepository.findById(request.getArrondissementId());
                arrondissement.ifPresent(adresse::setArrondissement);
            }
            
            if (request.getCommuneId() != null) {
                Optional<DivisionMali> commune = divisionRepository.findById(request.getCommuneId());
                commune.ifPresent(adresse::setCommune);
            }
            
            adresse.setLocalite(request.getLocalite());
            person.setAdresse(adresse);
        }

        return personRepository.save(person);
    }

    public Person createPerson(Person person) {
        return personRepository.save(person);
    }

    public List<Person> findAll() {
        return personRepository.findAll();
    }

    public Optional<Person> findById(String id) {
        return personRepository.findById(id);
    }
}
