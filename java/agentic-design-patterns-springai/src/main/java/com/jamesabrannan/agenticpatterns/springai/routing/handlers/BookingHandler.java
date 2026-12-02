package com.jamesabrannan.agenticpatterns.springai.routing.handlers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import com.jamesabrannan.agenticpatterns.springai.handler.RequestHandler;

/**
 * Provides instructions for acknowledging travel requests without making bookings.
 *
 * @file BookingHandler.java
 * @author James Brannan
 * @date 2026-11-26
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Component
public class BookingHandler extends RequestHandler {

    public static final String INSTRUCTIONS = """
            You are a booking assistant.
            Acknowledge the user's travel request without asking questions or requesting additional details.
            Keep your response brief.
            Do not claim to have booked anything or checked live availability.
            """;

    public BookingHandler(ChatClient chatClient) {
        super(chatClient);
    }

}
