package com.example.aitoolfinder.Repository;


import com.example.aitoolfinder.models.Tool;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToolRepository extends JpaRepository<Tool, Long> {
}

