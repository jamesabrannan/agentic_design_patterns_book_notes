package com.jamesabrannan.agenticpatterns.mcp.server;

import io.modelcontextprotocol.server.transport.DefaultServerTransportSecurityValidator;
import io.modelcontextprotocol.server.transport.ServerHttpHeaderValidator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Secures the local MCP endpoint and enables authorization of MCP methods.
 *
 * @file SecurityConfig.java
 * @author James Brannan
 * @date 2026-12-28
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James A Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public UserDetailsService users() {
        // These fixed credentials are only for the local blog demonstration.
        return new InMemoryUserDetailsManager(
                User.withUsername("bob").password("{noop}password").roles("USER").build());
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/mcp", "/mcp/**").hasRole("USER")
                        .anyRequest().denyAll())
                .httpBasic(Customizer.withDefaults())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // Only the local MCP endpoint is excluded for direct non-browser clients.
                .csrf(csrf -> csrf.ignoringRequestMatchers("/mcp", "/mcp/**"))
                .build();
    }

    @Bean
    public ServerHttpHeaderValidator mcpHeaderValidator(@Value("${server.port}") int port) {
        return DefaultServerTransportSecurityValidator.builder()
                .allowedHost("localhost:" + port)
                .allowedHost("127.0.0.1:" + port)
                .allowedHost("host.docker.internal:" + port)
                .allowedOrigin("http://localhost:" + port)
                .allowedOrigin("http://127.0.0.1:" + port)
                .build();
    }
}
