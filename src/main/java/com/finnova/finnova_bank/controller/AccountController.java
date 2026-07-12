package com.finnova.finnova_bank.controller;

import com.finnova.finnova_bank.entity.Account;
import com.finnova.finnova_bank.entity.Transaction;
import com.finnova.finnova_bank.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    // Create Account
    @PostMapping("/create")
    public Account createAccount(@RequestParam String type) {
        return accountService.createAccount(type);
    }

    // Deposit
    @PostMapping("/deposit")
    public String deposit(
            @RequestParam String accountNumber,
            @RequestParam double amount) {
        return accountService.deposit(accountNumber, amount);
    }

    // Withdraw
    @PostMapping("/withdraw")
    public String withdraw(
            @RequestParam String accountNumber,
            @RequestParam double amount) {
        return accountService.withdraw(accountNumber, amount);
    }

    // Transfer
    @PostMapping("/transfer")
    public String transfer(
            @RequestParam String fromAccount,
            @RequestParam String toAccount,
            @RequestParam double amount) {
        return accountService.transfer(fromAccount, toAccount, amount);
    }

    // Check Balance
    @GetMapping("/balance/{accountNumber}")
    public double getBalance(@PathVariable String accountNumber) {
        return accountService.getBalance(accountNumber);
    }

    // Transaction History
    @GetMapping("/transactions/{accountNumber}")
    public List<Transaction> getTransactions(@PathVariable String accountNumber) {
        return accountService.getTransactions(accountNumber);
    }
    @GetMapping("/all")
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }
}