package com.erasm.erasm.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasm.erasm.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

}