package com.jamesabrannan.agenticpatterns.springai;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.jamesabrannan.agenticpatterns.springai.authentication.AuthenticationService;
import com.jamesabrannan.agenticpatterns.springai.mcp.GoogleDriveMcpExampleService;
import com.jamesabrannan.agenticpatterns.springai.memory.SimpleMemoryExampleService;
import com.jamesabrannan.agenticpatterns.springai.memory.H2MemoryExampleService;
import com.jamesabrannan.agenticpatterns.springai.pipeline.PipelineExampleService;
import com.jamesabrannan.agenticpatterns.springai.routing.service.RoutingExampleService;
import com.jamesabrannan.agenticpatterns.springai.tools.ToolsExampleService;

/**
 * Starts the Spring Boot application and runs the selected agentic pattern example.
 *
 * @file AgenticpatternsApplication.java
 * @author James Brannan
 * @date 2026-11-26
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@SpringBootApplication
public class AgenticpatternsApplication implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(AgenticpatternsApplication.class);

    private final AuthenticationService authenticationService;
    private final RoutingExampleService routingExampleService;
    private final PipelineExampleService pipelineExampleService;
    private final ToolsExampleService toolsExampleService;
    private final SimpleMemoryExampleService simpleMemoryExampleService;
    private final H2MemoryExampleService h2MemoryExampleService;
    private final GoogleDriveMcpExampleService googleDriveMcpExampleService;

    public AgenticpatternsApplication(RoutingExampleService routingExampleService,
            PipelineExampleService pipelineExampleService, ToolsExampleService toolsExampleService,
            SimpleMemoryExampleService simpleMemoryExampleService,
            H2MemoryExampleService h2MemoryExampleService,
            AuthenticationService authenticationService, GoogleDriveMcpExampleService googleDriveMcpExampleService) {

        this.authenticationService = authenticationService;
        this.routingExampleService = routingExampleService;
        this.pipelineExampleService = pipelineExampleService;
        this.toolsExampleService = toolsExampleService;
        this.simpleMemoryExampleService = simpleMemoryExampleService;
        this.h2MemoryExampleService = h2MemoryExampleService;
        this.googleDriveMcpExampleService = googleDriveMcpExampleService;
    }

    public static void main(String[] args) {
        SpringApplication.run(AgenticpatternsApplication.class, args);
        logger.debug("Spring application and command-line runner completed startup processing");
    }

    @Override
    public void run(String... args) throws IOException {
        String username = "alice";
        String password = "demo-password";
        String authenticatedUserId = authenticationService.authenticate(username, password);
        logger.info("Authenticated user: {}", authenticatedUserId);

        logger.debug("Selecting example from {} command-line arguments", args.length);
        if (args.length > 0 && "ROUTING".equalsIgnoreCase(args[0])) {
            logger.debug("Running routing example");
            routingExampleService.runExample();
            logger.debug("Routing example finished");
        } else if (args.length > 0 && "PIPELINE".equalsIgnoreCase(args[0])) {
            logger.debug("Running pipeline example");
            pipelineExampleService.runExample();
            logger.debug("Pipeline example finished");
        } else if (args.length > 0 && "TOOLS".equalsIgnoreCase(args[0])) {
            logger.debug("Running tools example");
            toolsExampleService.runExample();
            logger.debug("Tools example finished");
        }
        else if (args.length > 0 && "MEMORY".equalsIgnoreCase(args[0])) {
            logger.debug("Memory example");
            simpleMemoryExampleService.runExample(authenticatedUserId);
            logger.debug("Memory example finished");
        }
        else if (args.length > 0 && "H2MEMORY".equalsIgnoreCase(args[0])) {
            logger.debug("Running H2 memory example");
            h2MemoryExampleService.runExample(authenticatedUserId, Boolean.getBoolean(args[1]));
            logger.debug("H2 memory example finished");
        }
        else if (args.length > 0 && "MCP".equalsIgnoreCase(args[0])) {
            logger.debug("Running MCP example");
            logger.info("{}", googleDriveMcpExampleService.runExample());
            logger.debug("MCP example finished");
        }
        else {
            logger.info("No supported example selected; use ROUTING, PIPELINE, TOOLS, MEMORY, H2MEMORY, or MCP");
        }
    }
}
