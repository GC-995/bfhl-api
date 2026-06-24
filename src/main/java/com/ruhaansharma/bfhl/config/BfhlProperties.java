package com.ruhaansharma.bfhl.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "bfhl")
public record BfhlProperties(
        String fullName,
        String dateOfBirth,
        String email,
        String rollNumber
) {
    public String userId() {
        return fullName.trim().toLowerCase().replaceAll("\\s+", "_") + "_" + dateOfBirth;
    }
}
