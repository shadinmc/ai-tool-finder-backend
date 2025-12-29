package com.example.aitoolfinder.controllers;

import com.example.aitoolfinder.Repository.ToolRepository;
import com.example.aitoolfinder.models.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tools")
public class ToolController {

    @Autowired
    private ToolRepository toolRepo;

    @GetMapping
    public List<Tool> getAllTools() {
        return toolRepo.findAll();
    }
    @GetMapping("/filter")
    public List<Tool> filterTools(
            @RequestParam String category,
            @RequestParam String pricingType,
            @RequestParam double rating) {

        return toolRepo.findAll().stream()
                .filter(t -> t.getCategory().equalsIgnoreCase(category))
                .filter(t -> t.getPricingType().equalsIgnoreCase(pricingType))
                .filter(t -> t.getAverageRating() >= rating)
                .toList();
    }

}

