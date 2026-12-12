package com.example.school.repository;

import com.example.school.model.UserRole;
import com.example.school.model.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRolesRepository extends JpaRepository<UserRole, UserRoleId> {
}
