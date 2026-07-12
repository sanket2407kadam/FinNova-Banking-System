package com.finnova.finnova_bank.dto;

import lombok.Data;

@Data
public class RegisterRequest {

    private String fullName;   // ✅ required
    private String email;      // ✅ required
    private String password;   // ✅ required
}
