package com.jamesabrannan.agenticpatterns.springai.pipeline.handlers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.jamesabrannan.agenticpatterns.springai.handler.RequestHandler;

/**
 * Extracts technical specifications from product text using the shared chat client.
 *
 * @file ExtractHandler.java
 * @author James Brannan
 * @date 2026-11-30
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Component
public class ExtractHandler extends RequestHandler {

    private static final Logger logger = LoggerFactory.getLogger(ExtractHandler.class);
	
	 private static final String INSTRUCTIONS = """
	            Extract the technical specifications from the following text.
	            """;
	 
	 ExtractHandler(ChatClient client){
		 super(client);
	 }
	 
	 public String handle(String request) {
		 logger.debug("Extraction instructions: {}", INSTRUCTIONS.replace("\r", "\\r").replace("\n", "\\n"));
		 logger.debug("Extraction input: {}", request.replace("\r", "\\r").replace("\n", "\\n"));
		 String response = super.handle(request, INSTRUCTIONS);
		 logger.debug("Extraction response: {}", String.valueOf(response).replace("\r", "\\r").replace("\n", "\\n"));
		 return response;
	 }

}
