package com.jamesabrannan.springai.agenticpatterns.routing.handlers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import com.jamesabrannan.springai.agenticpatterns.handler.RequestHandler;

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
