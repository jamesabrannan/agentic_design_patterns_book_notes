package com.jamesabrannan.agenticpatterns.springai.routing.handlers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import com.jamesabrannan.agenticpatterns.springai.handler.RequestHandler;

/**
 * Provides instructions for responding to unclear requests.
 *
 * @file UnclearHandler.java
 * @author James Brannan
 * @date 2026-11-26
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Component
public class UnclearHandler extends RequestHandler {

    public static final String INSTRUCTIONS = """
            Reply only with: Your request was unclear.
            Do not ask questions or request additional details.
            """;

    public UnclearHandler(ChatClient chatClient) {
        super(chatClient);
    }
}
