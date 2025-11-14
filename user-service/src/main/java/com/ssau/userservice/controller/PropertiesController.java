package com.ssau.userservice.controller;

import com.ssau.userservice.config.ServiceDescriptionConfig;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/properties")
public class PropertiesController {
    private final ServiceDescriptionConfig descriptionConfig;

    public PropertiesController(ServiceDescriptionConfig descriptionConfig) {
        this.descriptionConfig = descriptionConfig;
    }

    @GetMapping("/description")
    public String getServiceDescription() {
        return descriptionConfig.getDescription();
    }
}