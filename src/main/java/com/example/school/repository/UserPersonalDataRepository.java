package com.example.school.repository;

import com.example.school.model.User;
import com.example.school.model.UserPersonalData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserPersonalDataRepository  extends JpaRepository<UserPersonalData, Long> {
}
