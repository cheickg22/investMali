package com.investmali.investMali.controllers.creationentreprise;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.investmali.investMali.DTO.request.PersonRequestDto;
import com.investmali.investMali.DTO.response.PersonResponseDto;
import com.investmali.investMali.model.entreprise.Person;
import com.investmali.investMali.services.creationentreprise.impl.PersonService;
import com.investmali.investMali.repository.RoleRepository;
import com.investmali.investMali.repository.EntrepriseRepository;
import com.investmali.investMali.repository.DivisionMaliRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/creation-entreprise/person")
@RequiredArgsConstructor
public class PersonController {
    private final PersonService personService;
    private final RoleRepository roleRepository;
    private final EntrepriseRepository entrepriseRepository;
    private final DivisionMaliRepository divisionRepository;

    @GetMapping
    public ResponseEntity<List<PersonResponseDto>> listPersons() {
        List<Person> persons = personService.findAll();
        List<PersonResponseDto> dtos = persons.stream().map(this::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonResponseDto> getPerson(@PathVariable String id) {
        return personService.findById(id)
                .map(p -> ResponseEntity.ok(toDto(p)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PersonResponseDto> createPerson(@Valid @RequestBody PersonRequestDto request) {
        try {
            Person person = personService.createPerson(request);
            return ResponseEntity.ok(toDto(person));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/legacy")
    public Person createPersonLegacy(@RequestBody Person person) {
        return personService.createPerson(person);
    }

    private PersonResponseDto toDto(Person p) {
        PersonResponseDto dto = new PersonResponseDto();
        dto.setId(p.getId());
        dto.setNom(p.getNom());
        dto.setPrenom(p.getPrenom());
        dto.setEmail(p.getEmail());
        dto.setTelephone(p.getTelephone());
        dto.setSexe(p.getSexe());
        dto.setTypePersonne(p.getTypePersonne());
        dto.setNationalite(p.getNationalite());
        dto.setNumeroPiece(p.getNumeroPiece());

        if (p.getRole() != null) {
            dto.setRoleId(p.getRole().getId());
            roleRepository.findById(p.getRole().getId()).ifPresent(r -> dto.setRoleNom(r.getNom()));
        }
        if (p.getEntreprise() != null) {
            dto.setEntrepriseId(p.getEntreprise().getId());
            entrepriseRepository.findById(p.getEntreprise().getId()).ifPresent(e -> dto.setEntrepriseNom(e.getNom()));
        }
        if (p.getAdresse() != null) {
            if (p.getAdresse().getRegion() != null) {
                String id = p.getAdresse().getRegion().getId();
                dto.setRegionId(id);
                divisionRepository.findById(id).ifPresent(d -> dto.setRegionNom(d.getNom()));
            }
            if (p.getAdresse().getCercle() != null) {
                String id = p.getAdresse().getCercle().getId();
                dto.setCercleId(id);
                divisionRepository.findById(id).ifPresent(d -> dto.setCercleNom(d.getNom()));
            }
            if (p.getAdresse().getArrondissement() != null) {
                String id = p.getAdresse().getArrondissement().getId();
                dto.setArrondissementId(id);
                divisionRepository.findById(id).ifPresent(d -> dto.setArrondissementNom(d.getNom()));
            }
            if (p.getAdresse().getCommune() != null) {
                String id = p.getAdresse().getCommune().getId();
                dto.setCommuneId(id);
                divisionRepository.findById(id).ifPresent(d -> dto.setCommuneNom(d.getNom()));
            }
            dto.setLocalite(p.getAdresse().getLocalite());
        }
        return dto;
    }
}
