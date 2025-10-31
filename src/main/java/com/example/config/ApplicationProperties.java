package com.example.config;

import com.example.model.Credentials;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Pojo containing the secrets defined in the HashiCorp Vault
 *
 * @author julianwalter
 */
@Data
@Configuration
@ConfigurationProperties
public class ApplicationProperties {
    private Credentials credentialsService1;
    private Credentials credentialsService2;
}