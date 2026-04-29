package com.auth.security.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.auth.security.model.User;

public interface UserRepository extends JpaRepository<User,Long>{
Optional<User> findByEmail(String email);
}
