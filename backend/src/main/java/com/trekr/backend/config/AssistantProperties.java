package com.trekr.backend.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
@Setter
@ConfigurationProperties(prefix = "assistant")
public class AssistantProperties {
    private String baseUrl;
    private String apiKey;
    private String model;
}