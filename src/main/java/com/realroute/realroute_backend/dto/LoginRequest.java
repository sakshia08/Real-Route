package com.realroute.realroute_backend.dto;


// LoginRequest.java (DTO)
import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
