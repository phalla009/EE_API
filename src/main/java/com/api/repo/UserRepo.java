package com.api.repo;

import com.api.entities.User;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
	Optional<User> findByEmail(String email);

	Optional<User> findByPhonenumber(String phonenumber);

	Optional<User> findByUsername(String username);
}