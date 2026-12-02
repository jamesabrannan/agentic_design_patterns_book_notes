package com.jamesabrannan.agenticpatterns.springai.tools;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

/**
 * Runs the tool use example with document generation, product, and order tools.
 *
 * @file ToolsExampleService.java
 * @author James Brannan
 * @date 2026-12-02
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Service
public class ToolsExampleService {

	private static final Logger logger = LoggerFactory.getLogger(ToolsExampleService.class);
	private final ChatClient chatClient;
	private final DocumentUtility documentUtility;
	private final ToolCallback productTools;
	private final OrderTools orderTools;


public ToolsExampleService(ChatClient chatClient, DocumentUtility documentUtility,
        ToolCallback productTools, OrderRepository orderRepository) {
    this.chatClient = chatClient;
    this.documentUtility = documentUtility;
    this.productTools = productTools;
    this.orderTools = new OrderTools(orderRepository);
}

	public void runExample(){
		
		try {
		Files.createDirectories(Path.of("output"));
		
		String userPrompt = new ClassPathResource("userprompt.txt")
				.getContentAsString(StandardCharsets.UTF_8);

		String response = chatClient.prompt()
				.user(userPrompt)
				.tools(documentUtility, productTools, orderTools)
				.call()
				.content();
		
		logger.info("{}", response);
		} catch(IOException exception) {
			logger.error(exception.getMessage());
		}
	}
}
