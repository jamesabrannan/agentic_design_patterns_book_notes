package com.jamesabrannan.agenticpatterns.langchain4j.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;

import com.jamesabrannan.agenticpatterns.langchain4j.provider.ProviderModelSettings;

import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

/**
 * Runs the LangChain4j tool use example to request PDF and RTF product and order reports.
 *
 * @file ToolsExample.java
 * @author James Brannan
 * @date 2026-12-02
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James A Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
public class ToolsExample {

    private static final Logger logger = LoggerFactory.getLogger(ToolsExample.class);
	
	public static final String SYSTEM_PROMPT = """
	        Create a PDF report with all products and order totals grouped by product.
	        Include each product’s name, available quantity, and unit price.
	        For orders, include the order count, total quantity ordered,
	        and total amount for each product.

	        Sort both sections by product name, show monetary amounts to two decimal places,
	        and save the report as ./output/output.pdf.
	        Then save the report as ./output/output.rtf.
	        """;

    public static void main(String[] args) {
        Database database;
        try {
            database = new Database(Path.of("data/products.db"));
            Files.createDirectories(Path.of("output"));
        } catch (IOException | SQLException exception) {
            logger.error("Unable to prepare the database and output folder", exception);
            return;
        }

        ProductTools productTools = new ProductTools(new ProductRepository(database));
        OrderTools orderTools = new OrderTools(new OrderRepository(database));

        OpenAiChatModel model = OpenAiChatModel.builder()
                .apiKey(ProviderModelSettings.API_KEY)
                .modelName(ProviderModelSettings.MODEL_NAME)
                .build();

        ToolsAssistant assistant = AiServices.builder(ToolsAssistant.class)
                .chatModel(model)
                .tools(productTools, new DocumentUtility(), orderTools)
                .beforeToolExecution(tool -> logger.info(
                        "Executing tool: {}",
                        tool.request().name().replaceAll("[\\r\\n\\t]", " ")))
                .afterToolExecution(tool -> logger.info(
                        "Tool execution finished: {}",
                        tool.request().name().replaceAll("[\\r\\n\\t]", " ")))
                .build();

        logger.info("Running product and order report tools example");
        assistant.chat(SYSTEM_PROMPT);
        logger.info("Report tools example completed");
    }
}
