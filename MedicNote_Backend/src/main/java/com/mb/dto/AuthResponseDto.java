package com.mb.dto;

public class AuthResponseDto {

    private String jwt;
    public AuthResponseDto(String jwt) { this.jwt = jwt; }
    public String getJwt() { return jwt; }
}
