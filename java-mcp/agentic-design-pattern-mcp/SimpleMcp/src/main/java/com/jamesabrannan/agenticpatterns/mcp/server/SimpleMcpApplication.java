package com.jamesabrannan.agenticpatterns.mcp.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Provides the MCP server application skeleton.
 *
 * @file SimpleMcpApplication.java
 * @author James Brannan
 * @date 2026-12-28
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James A Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@SpringBootApplication
public class SimpleMcpApplication {

    public static void main(String[] args) {
        SpringApplication.run(SimpleMcpApplication.class, args);
    }
}
