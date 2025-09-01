package com.investmali.investMali.controllers.users;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.investmali.investMali.controllers.users.dto.UserDto;
import com.investmali.investMali.model.Users.Users;
import com.investmali.investMali.repository.UsersRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UsersController {

    private final UsersRepository usersRepository;

    @GetMapping
    public ResponseEntity<List<UserDto>> listUsers() {
        List<Users> users = usersRepository.findAll();
        List<UserDto> dtos = users.stream().map(this::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable String id) {
        return usersRepository.findById(id)
                .map(this::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    private UserDto toDto(Users u) {
        return new UserDto(
            u.getId(),
            u.getNom(),
            u.getPrenom(),
            u.getEmail(),
            u.getRole()
        );
    }
}
