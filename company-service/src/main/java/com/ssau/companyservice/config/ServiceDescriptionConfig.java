package com.ssau.companyservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceDescriptionConfig {

    @Value("${custom.property.description}")
    private String description;

    // Конструктор по умолчанию
    public ServiceDescriptionConfig() {}

    // Геттер для description
    public String getDescription() {
        return description;
    }

    // Можете добавить сеттер, если потребуется
    public void setDescription(String description) {
        this.description = description;
    }
}