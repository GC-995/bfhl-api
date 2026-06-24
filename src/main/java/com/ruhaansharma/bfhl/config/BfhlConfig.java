package com.ruhaansharma.bfhl.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(BfhlProperties.class)
public class BfhlConfig {
}
