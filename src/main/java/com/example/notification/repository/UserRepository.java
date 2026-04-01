package com.example.notification.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.notification.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}