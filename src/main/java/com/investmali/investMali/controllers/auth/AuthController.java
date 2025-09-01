package com.investmali.investMali.controllers.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.investmali.investMali.model.Users.Users;
import com.investmali.investMali.repository.UsersRepository;
import com.investmali.investMali.security.JwtUtil;
import com.investmali.investMali.controllers.auth.dto.LoginRequest;
import com.investmali.investMali.controllers.auth.dto.LoginResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

@RestController
@RequestMapping("/auth")
public class AuthController {

  private final UsersRepository usersRepository;
  private final PasswordEncoder passwordEncoder;
  private final AuthenticationManager authenticationManager;
  private final JwtUtil jwtUtil;

  public AuthController(UsersRepository usersRepository, PasswordEncoder passwordEncoder,
                        AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
    this.usersRepository = usersRepository;
    this.passwordEncoder = passwordEncoder;
    this.authenticationManager = authenticationManager;
    this.jwtUtil = jwtUtil;
  }

  @PostMapping("/register")
  public ResponseEntity<?> register(@RequestBody Users payload) {
    if (payload.getEmail() == null || payload.getEmail().isBlank()) {
      return ResponseEntity.badRequest().body("Email obligatoire");
    }
    if (payload.getPassword() == null || payload.getPassword().isBlank()) {
      return ResponseEntity.badRequest().body("Mot de passe obligatoire");
    }
    if (usersRepository.findByEmail(payload.getEmail()).isPresent()) {
      return ResponseEntity.badRequest().body("Email déjà utilisé");
    }
    payload.setPassword(passwordEncoder.encode(payload.getPassword()));
    if (payload.getRole() == null || payload.getRole().isBlank()) {
      payload.setRole("USER");
    }
    Users saved = usersRepository.save(payload);
    // Ne pas renvoyer le mot de passe
    saved.setPassword(null);
    return ResponseEntity.ok(saved);
  }

  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody LoginRequest request) {
    if (request.getEmail() == null || request.getEmail().isBlank() ||
        request.getPassword() == null || request.getPassword().isBlank()) {
      return ResponseEntity.badRequest().body("Email et mot de passe sont obligatoires");
    }
    try {
      Authentication auth = authenticationManager.authenticate(
          new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
      );
      String token = jwtUtil.generateToken(request.getEmail());
      return ResponseEntity.ok(new LoginResponse(token));
    } catch (AuthenticationException ex) {
      return ResponseEntity.status(401).body("Identifiants invalides");
    }
  }
}

