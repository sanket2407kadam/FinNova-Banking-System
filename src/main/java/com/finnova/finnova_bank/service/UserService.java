package com.finnova.finnova_bank.service;

import com.finnova.finnova_bank.dto.LoginRequest;
import com.finnova.finnova_bank.dto.RegisterRequest;

public interface UserService {

    String register(RegisterRequest request);

    String login(LoginRequest request);
}