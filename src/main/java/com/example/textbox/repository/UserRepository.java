package com.example.textbox.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.textbox.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

    User findByEmail(String email);
}
