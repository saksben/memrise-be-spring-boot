package com.memrise.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.memrise.backend.models.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
