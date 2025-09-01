package com.investmali.investMali.controllers.creationentreprise;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.investmali.investMali.model.entreprise.Role;
import com.investmali.investMali.repository.RoleRepository;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleRepository roleRepository;

    @GetMapping
    public ResponseEntity<List<Role>> list() {
        return ResponseEntity.ok(roleRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<Role> create(@Valid @RequestBody CreateRoleRequest request) {
        Role role = new Role();
        role.setNom(request.getNom());
        Role saved = roleRepository.save(role);
        return ResponseEntity.ok(saved);
    }

    @Data
    public static class CreateRoleRequest {
        @NotBlank(message = "Le nom du rôle est obligatoire")
        private String nom;
    }
}
