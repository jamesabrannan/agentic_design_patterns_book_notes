package com.jamesabrannan.agenticpatterns.springai.pipeline;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.jamesabrannan.agenticpatterns.springai.pipeline.handlers.ExtractHandler;
import com.jamesabrannan.agenticpatterns.springai.pipeline.handlers.FormatHandler;

/**
 * Chains specification extraction and JSON formatting into a sequential pipeline.
 *
 * @file PipelineAgent.java
 * @author James Brannan
 * @date 2026-11-30
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Component
public class PipelineAgent {

    private static final Logger logger = LoggerFactory.getLogger(PipelineAgent.class);
	
	 private static final String inputText = """
			    Experience the power to take on your day with a laptop built around a
			    3.5 GHz octa-core processor and 16GB of RAM. Whether you’re moving between
			    work projects, browsing your favorite sites, or enjoying your downtime,
			    this combination puts capable performance at your fingertips.

			    A spacious 1TB NVMe SSD gives you room for your documents, photos,
			    applications, and media, along with fast access to the files you need.
			    From your first task of the morning to your next creative project,
			    this laptop brings processing power, memory, and storage together
			    to help you keep moving.
			    """;
	
	private final ExtractHandler extractHandler;
	private final FormatHandler formatHandler;
	
	PipelineAgent(ExtractHandler extractHandler, FormatHandler formatHandler, ChatClient chatClient){
		this.extractHandler = extractHandler;
		this.formatHandler = formatHandler;
	}

	 public String executePipeline() {
		 logger.info("Pipeline stage: {}", "extract specifications");
		 String response = this.extractHandler.handle(inputText).trim();
		 logger.info("Extraction stage completed");
		 logger.info("Pipeline stage: {}", "format specifications as JSON");
		 String result = this.formatHandler.handle(response).trim();
		 logger.info("Formatting stage completed");
		 logger.debug("Final pipeline output: {}", result.replace("\r", "\\r").replace("\n", "\\n"));
		 logger.info("Pipeline completed; generated output has not been JSON-validated");
		 return result;
	 }

}
