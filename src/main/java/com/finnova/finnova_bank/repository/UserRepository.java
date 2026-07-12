package com.finnova.finnova_bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.finnova.finnova_bank.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
}