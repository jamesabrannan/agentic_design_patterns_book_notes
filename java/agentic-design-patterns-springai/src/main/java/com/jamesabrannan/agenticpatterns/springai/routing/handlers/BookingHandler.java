package com.jamesabrannan.agenticpatterns.springai.routing.handlers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import com.jamesabrannan.agenticpatterns.springai.handler.RequestHandler;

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
