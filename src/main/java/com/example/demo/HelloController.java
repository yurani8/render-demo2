package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

    @Value("${spring.profiles.active:default}")
    private String activeProfile;

    @GetMapping("/")
    public Map<String, Object> root() {
        return Map.of(
                "message", "Hola Render 👋",
                "profile", activeProfile,
                "status", "ok"
        );
    }
}
