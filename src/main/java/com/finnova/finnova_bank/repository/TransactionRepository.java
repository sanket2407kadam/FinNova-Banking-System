package com.finnova.finnova_bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.finnova.finnova_bank.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByFromAccountOrToAccount(String fromAccount, String toAccount);
}