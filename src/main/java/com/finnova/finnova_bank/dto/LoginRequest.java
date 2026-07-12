package com.finnova.finnova_bank.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}