package com.example.school.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateUserRequest {
    private String firstName;
    private String lastName;
    private LocalDate birthdate;

    private String username;
    private String password;

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }


    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Object getBirthDate() {
        return birthdate;
    }
}
