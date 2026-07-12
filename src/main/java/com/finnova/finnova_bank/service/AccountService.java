package com.finnova.finnova_bank.service;

import com.finnova.finnova_bank.entity.Account;
import com.finnova.finnova_bank.entity.Transaction;
import com.finnova.finnova_bank.repository.AccountRepository;
import com.finnova.finnova_bank.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    // =========================
    // CREATE ACCOUNT
    // =========================
    public Account createAccount(String accountType) {

        Account account = Account.builder()
                .accountNumber(UUID.randomUUID().toString().substring(0, 10))
                .balance(0.0)
                .accountType(accountType.toUpperCase())
                .build();

        return accountRepository.save(account);
    }

    // =========================
    // DEPOSIT
    // =========================
    @Transactional
    public String deposit(String accountNumber, double amount) {

        if (amount <= 0) {
            throw new RuntimeException("Amount must be greater than 0");
        }

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setBalance(account.getBalance() + amount);

        transactionRepository.save(Transaction.builder()
                .type("DEPOSIT")
                .amount(amount)
                .timestamp(LocalDateTime.now())
                .toAccount(accountNumber)
                .build());

        return "Deposit Successful";
    }

    // =========================
    // WITHDRAW
    // =========================
    @Transactional
    public String withdraw(String accountNumber, double amount) {

        if (amount <= 0) {
            throw new RuntimeException("Amount must be greater than 0");
        }

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient Balance");
        }

        account.setBalance(account.getBalance() - amount);

        transactionRepository.save(Transaction.builder()
                .type("WITHDRAW")
                .amount(amount)
                .timestamp(LocalDateTime.now())
                .fromAccount(accountNumber)
                .build());

        return "Withdrawal Successful";
    }

    // =========================
    // TRANSFER
    // =========================
    @Transactional
    public String transfer(String fromAccountNumber, String toAccountNumber, double amount) {

        if (fromAccountNumber.equals(toAccountNumber)) {
            throw new RuntimeException("Cannot transfer to same account");
        }

        if (amount <= 0) {
            throw new RuntimeException("Amount must be greater than 0");
        }

        Account sender = accountRepository.findByAccountNumber(fromAccountNumber)
                .orElseThrow(() -> new RuntimeException("Sender account not found"));

        Account receiver = accountRepository.findByAccountNumber(toAccountNumber)
                .orElseThrow(() -> new RuntimeException("Receiver account not found"));

        if (sender.getBalance() < amount) {
            throw new RuntimeException("Insufficient Balance");
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        transactionRepository.save(Transaction.builder()
                .type("TRANSFER")
                .amount(amount)
                .timestamp(LocalDateTime.now())
                .fromAccount(fromAccountNumber)
                .toAccount(toAccountNumber)
                .build());

        return "Transfer Successful";
    }

    // =========================
    // CHECK BALANCE
    // =========================
    public double getBalance(String accountNumber) {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        return account.getBalance();
    }

    // =========================
    // VIEW TRANSACTIONS
    // =========================
    public List<Transaction> getTransactions(String accountNumber) {

        return transactionRepository
                .findByFromAccountOrToAccount(accountNumber, accountNumber);
    }
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }
}