package com.example.school.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.apache.catalina.User;

import java.time.LocalDate;

@Entity
@Table(name = "user_personal_data")
@Getter
@Setter
public class UserPersonalData {

    @Id
    private Long userId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    private String firstName;

    private String lastName;

    private LocalDate birthDate;

    public void setUser(com.example.school.model.User user) {
    }

    public void setFirstName(Object firstName) {
    }

    public void setLastName(Object lastName) {
    }

    public void setBirthDate(Object birthDate) {
    }
}