package com.example.school.repository;

import com.example.school.model.User;
import com.example.school.model.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserStatusRepository  extends JpaRepository<UserStatus, Long> {
}
