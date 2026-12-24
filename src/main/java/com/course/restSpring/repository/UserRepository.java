package com.course.restSpring.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.course.restSpring.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUserName(String userName);
    boolean existsByUserName(String userName);
}