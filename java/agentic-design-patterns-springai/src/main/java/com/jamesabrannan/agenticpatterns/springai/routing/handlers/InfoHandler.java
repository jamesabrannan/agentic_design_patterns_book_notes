package com.jamesabrannan.agenticpatterns.springai.routing.handlers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import com.jamesabrannan.agenticpatterns.springai.handler.RequestHandler;

/**
 * Provides instructions for answering general information requests.
 *
 * @file InfoHandler.java
 * @author James Brannan
 * @date 2026-11-26
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Component
public class InfoHandler extends RequestHandler {

    public static final String INSTRUCTIONS = """
            You are an information assistant.
            Answer the user's general knowledge question briefly and clearly.
            Acknowledge uncertainty when you do not know the answer.
            Do not claim to have searched the web or checked live information.
            Do not ask questions or request additional details.
            """;


    public InfoHandler(ChatClient chatClient) {
        super(chatClient);
    }
    
}
