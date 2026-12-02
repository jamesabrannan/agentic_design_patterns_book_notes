package com.jamesabrannan.agenticpatterns.springai.pipeline.handlers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.jamesabrannan.agenticpatterns.springai.handler.RequestHandler;

/**
 * Formats extracted technical specifications as a JSON object.
 *
 * @file FormatHandler.java
 * @author James Brannan
 * @date 2026-11-30
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Component
public class FormatHandler extends RequestHandler {

    private static final Logger logger = LoggerFactory.getLogger(FormatHandler.class);
	
	private static final String INSTRUCTIONS = """
		    Transform the following specifications into a JSON object with
		    "cpu", "memory", and "storage" as keys.
		    Return only the JSON object.
		    Do not include Markdown code fences, explanations, or other text.
		    """;

	FormatHandler(ChatClient client){
		super(client);
	}
	
	 public String handle(String request) {
		 logger.debug("Formatting instructions: {}", INSTRUCTIONS.replace("\r", "\\r").replace("\n", "\\n"));
		 logger.debug("Formatting input: {}", request.replace("\r", "\\r").replace("\n", "\\n"));
		 String response = super.handle(request, INSTRUCTIONS);
		 logger.debug("Formatting response: {}", String.valueOf(response).replace("\r", "\\r").replace("\n", "\\n"));
		 return response;
	 }
	
}
