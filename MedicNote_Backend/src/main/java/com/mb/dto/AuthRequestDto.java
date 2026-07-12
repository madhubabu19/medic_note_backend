package com.mb.dto;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
public class AuthRequestDto {
    private String email;
    private String password;
}
