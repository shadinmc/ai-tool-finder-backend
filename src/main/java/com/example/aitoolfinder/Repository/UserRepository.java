package com.example.aitoolfinder.Repository;


import com.example.aitoolfinder.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

