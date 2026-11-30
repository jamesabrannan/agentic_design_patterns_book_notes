package com.jamesabrannan.springai.agenticpatterns.routing.handlers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import com.jamesabrannan.springai.agenticpatterns.handler.RequestHandler;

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
