package com.finnova.finnova_bank.controller;

import com.finnova.finnova_bank.entity.Account;
import com.finnova.finnova_bank.entity.User;
import com.finnova.finnova_bank.repository.AccountRepository;
import com.finnova.finnova_bank.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserRepository userRepository;
    private final AccountRepository accountRepository;

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/accounts")
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }
}