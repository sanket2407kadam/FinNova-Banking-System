package com.finnova.finnova_bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.finnova.finnova_bank.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountNumber(String accountNumber);
}