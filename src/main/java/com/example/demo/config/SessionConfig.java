package com.example.demo.config;

import org.springframework.context.annotation.Configuration;

/**
 * Session configuration
 * Using standard HttpSession (no spring-session dependency needed)
 */
@Configuration
public class SessionConfig {
    // Standard HttpSession is auto-configured by Spring Boot
    // Session timeout can be configured in application.properties:
    // server.servlet.session.timeout=30m
}
