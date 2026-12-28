package com.jamesabrannan.agenticpatterns.mcp.application;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import io.modelcontextprotocol.modern.client.transport.McpHttpRequestCustomizer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * Starts the command-line MCP client demo and configures its MCP authentication.
 *
 * @file SimpleApplication.java
 * @author James Brannan
 * @date 2026-12-28
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James A Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@SpringBootApplication
public class SimpleApplication {

    public static void main(String[] args) {
        SpringApplication.run(SimpleApplication.class, args);
    }

    @Bean
    public McpHttpRequestCustomizer mcpAuthentication() {
        // Fixed credentials for the single-user local demonstration.
        String authorization = "Basic " + Base64.getEncoder()
                .encodeToString("bob:password".getBytes(StandardCharsets.UTF_8));
        return McpHttpRequestCustomizer.fromSync((request, headers, context) ->
                headers.set("Authorization", authorization));
    }
}
