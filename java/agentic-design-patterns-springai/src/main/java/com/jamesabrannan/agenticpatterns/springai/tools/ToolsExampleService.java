package com.jamesabrannan.agenticpatterns.springai.tools;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallback;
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
	
	private static final String SYSTEM_PROMPT = """
	        Create a PDF report with all products and order totals grouped by product.
	        Include each product’s name, available quantity, and unit price.
	        For orders, include the order count, total quantity ordered,
	        and total amount for each product.

	        Sort both sections by product name, show monetary amounts to two decimal places,
	        and save the report as ./output/output.pdf.
	        Then save the report as ./output/output.rtf.
	        """;


public ToolsExampleService(ChatClient chatClient, DocumentUtility documentUtility,
        ToolCallback productTools, OrderRepository orderRepository) {
    this.chatClient = chatClient;
    this.documentUtility = documentUtility;
    this.productTools = productTools;
    this.orderTools = new OrderTools(orderRepository);
}

	public void runExample(){
		
		String response = chatClient.prompt()
				.user(SYSTEM_PROMPT)
				.tools(documentUtility, productTools, orderTools)
				.call()
				.content();
		
		logger.info("{}", response);
	}
}
