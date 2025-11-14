package com.ssau.companyservice.controller;

import com.ssau.companyservice.config.ServiceDescriptionConfig;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Для автосвязывания через конструктор
@RestController
@RequestMapping("/properties")
public class PropertiesController {

    private final ServiceDescriptionConfig descriptionConfig;

    // Конструктор для внедрения зависимости
    public PropertiesController(ServiceDescriptionConfig descriptionConfig) {
        this.descriptionConfig = descriptionConfig;
    }

    @GetMapping("/description")
    public String getServiceDescription() {
        return descriptionConfig.getDescription();
    }
}