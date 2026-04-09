package com.stadtbild.backend.dtos;

public class LoginDetailsDTO {
    private String mailAddress;
    private String password;

    public LoginDetailsDTO(String mailAddress, String password) {
        this.mailAddress = mailAddress;
        this.password = password;
    }

    public String getMailAddress() {
        return mailAddress;
    }

    public String getPassword() {
        return password;
    }
}
