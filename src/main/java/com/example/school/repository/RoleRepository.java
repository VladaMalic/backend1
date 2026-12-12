package com.example.school.repository;

import com.example.school.model.Role;
import com.example.school.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository  extends JpaRepository<Role, Short> {
}
