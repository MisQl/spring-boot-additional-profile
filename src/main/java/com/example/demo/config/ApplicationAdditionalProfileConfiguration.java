package com.example.demo.config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.stereotype.Component;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 1)
public class ApplicationAdditionalProfileConfiguration implements EnvironmentPostProcessor {

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        var applicationAdditionalProfile = System.getenv("APPLICATION_ADDITIONAL_PROFILE");
        if (applicationAdditionalProfile == null || applicationAdditionalProfile.isBlank()) {
            return;
        }
        environment.addActiveProfile(applicationAdditionalProfile);
    }
}