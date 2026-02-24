package com.api.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.entities.Role;

@Repository
public interface RoleRepo extends JpaRepository<Role, Integer> {
}