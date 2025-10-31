package com.example.controller;

import com.example.config.ApplicationProperties;
import com.example.model.Credentials;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Simple controller to fetch the config provided by the HashiCorp Vault
 *
 * @author julianwalter
 */
@RestController
@RequiredArgsConstructor
public class ConfigurationController {
    private final ApplicationProperties configuration;

    @GetMapping("/config")
    public ResponseEntity<String> getTest(@RequestParam(required = false) Integer id) {
        if (id == null) {
            return ResponseEntity.ok("Please provide an id (int) as a query parameter");
        }

        return switch (id) {
            case 1 -> createResponse(configuration.getCredentialsService1());
            case 2 -> createResponse(configuration.getCredentialsService2());
            default -> ResponseEntity.badRequest().body("Please set ?id=1 or ?id=2");
        };
    }

    private ResponseEntity<String> createResponse(Credentials credentials) {
        if (credentials == null) {
            return ResponseEntity.internalServerError()
                    .body("Secrets could not be found in vault");
        }

        return ResponseEntity.ok("User: %s, password: %s".formatted(credentials.getUsername(), credentials.getPassword()));
    }
}
