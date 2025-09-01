package com.investmali.investMali.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.investmali.investMali.model.Users.Users;
import java.util.Optional;

public interface UsersRepository extends JpaRepository<Users, String>{
    Optional<Users> findByEmail(String email);
}
