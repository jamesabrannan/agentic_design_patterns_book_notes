package com.jamesabrannan.agenticpatterns.springai;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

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

    private final RoutingExampleService routingExampleService;
    private final PipelineExampleService pipelineExampleService;
    private final ToolsExampleService toolsExampleService;

    public AgenticpatternsApplication(RoutingExampleService routingExampleService, PipelineExampleService
    		pipelineExampleService, ToolsExampleService toolsExampleService) {
    	
        this.routingExampleService = routingExampleService;
        this.pipelineExampleService = pipelineExampleService;
        this.toolsExampleService = toolsExampleService;
    }

    public static void main(String[] args) {
        SpringApplication.run(AgenticpatternsApplication.class, args);
        logger.debug("Spring application and command-line runner completed startup processing");
    }

    @Override
    public void run(String... args) {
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
        else {
            logger.info("No supported example selected; use ROUTING");
        }
    }
}
