package com.jamesabrannan.agenticpatterns.springai.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;

/**
 * Provides shared model invocation behavior for request handlers.
 *
 * @file RequestHandler.java
 * @author James Brannan
 * @date 2026-11-26
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
public abstract class RequestHandler {

    private static final Logger logger = LoggerFactory.getLogger(RequestHandler.class);

    protected final ChatClient chatClient;

    protected RequestHandler(ChatClient chatClient) {
        this.chatClient = chatClient;
        logger.debug("{} initialized with the shared ChatClient", getClass().getSimpleName());
    }
    
    public String handle(String request, String instructions)
    {
    	logger.debug("Sending handler instructions and user request to the model");
    	String response = chatClient.prompt()
    			.system(instructions)
                .user(request)
                .call()
                .content();
    	return response;
    }
}
