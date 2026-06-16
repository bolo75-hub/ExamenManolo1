package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.domain.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Spring sepa buscar por el campo 'name' de tu clase User
    Optional<User> findByName(String name);
}
