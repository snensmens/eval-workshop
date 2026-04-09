package com.stadtbild.backend.dtos;

public class RegistrationDetailsDTO {
    private String mailAddress;
    private String password;
    private String name;

    public RegistrationDetailsDTO(String mailAddress, String password, String name) {
        this.mailAddress = mailAddress;
        this.password = password;
        this.name = name;
    }

    public String getMailAddress() {
        return mailAddress;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }
}
