package com.investmali.investMali.security;

import java.util.Collections;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.investmali.investMali.model.Users.Users;
import com.investmali.investMali.repository.UsersRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

  private final UsersRepository usersRepository;

  public CustomUserDetailsService(UsersRepository usersRepository) {
    this.usersRepository = usersRepository;
  }

  @Override
  public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
    Users u = usersRepository.findByEmail(email)
        .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé avec l'email: " + email));

    String role = (u.getRole() != null && !u.getRole().isBlank()) ? u.getRole() : "USER";

    return new User(
        u.getEmail(),
        u.getPassword(),
        Collections.singleton(new SimpleGrantedAuthority("ROLE_" + role.toUpperCase()))
    );
  }
}
