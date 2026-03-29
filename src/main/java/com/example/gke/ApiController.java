package com.example.gke;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
                "service", "java-gke-demo",
                "status", "ok",
                "message", "Hello from GKE — open this URL in your browser.");
    }

    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
}
