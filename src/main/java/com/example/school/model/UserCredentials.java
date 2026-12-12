package com.example.school.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.apache.catalina.User;

@Entity
@Table(name = "user_credentials")
@Getter
@Setter
public class UserCredentials {

    @Id
    private Long userId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;


    public void setUser(com.example.school.model.User user) {
    }

    public void setPasswordHash(Object password) {
    }

    public void setUsername(Object username) {
    }
}