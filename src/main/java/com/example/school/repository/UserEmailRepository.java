package com.example.school.repository;

import com.example.school.model.User;
import com.example.school.model.UserEmail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserEmailRepository  extends JpaRepository<UserEmail, Long> {
}
