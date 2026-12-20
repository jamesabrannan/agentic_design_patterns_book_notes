package com.jamesabrannan.agenticpatterns.springai.memory;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.CreateSessionRequest;
import org.springframework.ai.session.SessionAttributes;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * Demonstrates conversation memory persisted in a separate file-backed H2 database.
 *
 * @file H2MemoryExampleService.java
 * @author James Brannan
 * @date 2026-12-08
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Service
public class H2MemoryExampleService {

    private static final Logger logger = LoggerFactory.getLogger(H2MemoryExampleService.class);
    private final ChatClient h2MemoryChatClient;
    private final SessionService sessionService;

    public H2MemoryExampleService(@Qualifier("h2MemoryChatClient") ChatClient h2MemoryChatClient,
            @Qualifier("h2SessionService") SessionService sessionService) {
        this.h2MemoryChatClient = h2MemoryChatClient;
        this.sessionService = sessionService;
    }

    public void runExample(String authenticatedUserId, Boolean isClearSession) {
        
    	if(isClearSession) clearSession(authenticatedUserId);
    	
    	String sessionId = sessionService.findOrCreate(
    	        CreateSessionRequest.builder()
    	                .id(authenticatedUserId)
    	                .metadata(SessionAttributes.PRINCIPAL_NAME, authenticatedUserId)
    	                .build())
    	        .id();
        
    	String systemPrompt = """
    	        You are a historical analyst specializing in North and South America.
    	        Write concise, formal academic prose in complete sentences and paragraphs.
    	        Use neutral, factual language. Do not invent facts.
    	        """;

    	String userPrePrompt = """
    	        Briefly state any facts about Brazil mentioned earlier in this conversation.
    	        Use only the conversation history.
    	        If none were mentioned, reply only: No Memory Details.
    	        """;

    	String userPromptOne = """
    	        Describe what was happening in North and South America around
    	        October 1, 1968 in one or two paragraphs.
    	        """;

    	String userPromptTwo = "Where is the capital of Brazil?";

    	String userPromptThree = """
    	        Summarize very briefly the historical discussion about October 1, 1968
    	        from this conversation, excluding the separate geography question.
    	        Use only what was already discussed.
    	        """;
        
        String response = h2MemoryChatClient.prompt()
                .user(userPrePrompt)
                .system(systemPrompt)
                .advisors(SessionAdvisors.session(sessionId))
                .call()
                .content();
        
        logger.info("Pre H2 chat response: {}", formatResponse(response));

        response = h2MemoryChatClient.prompt()
                .user(userPromptOne)
                .system(systemPrompt)
                .advisors(SessionAdvisors.session(sessionId))
                .call()
                .content();
        logger.info("First H2 chat response: {}", formatResponse(response));

        response = h2MemoryChatClient.prompt()
        		.system(systemPrompt)
                .user(userPromptTwo)
                .advisors(SessionAdvisors.session(sessionId))
                .call()
                .content();
        logger.info("Second H2 chat response: {}", formatResponse(response));

        response = h2MemoryChatClient.prompt()
        		.system(systemPrompt)
                .user(userPromptThree)
                .advisors(SessionAdvisors.session(sessionId))
                .call()
                .content();
        logger.info("Third H2 chat response: {}", formatResponse(response));
       
    }

    private String formatResponse(String response) {
        if (response == null) {
            return "(no response)";
        }

        StringBuilder formatted = new StringBuilder();
        for (String line : response.replaceAll("[\\p{Cntrl}&&[^\\r\\n\\t]]", "").split("\\R", -1)) {
            formatted.append(System.lineSeparator()).append("    ");
            int lineLength = 0;
            for (String word : line.strip().split("\\s+")) {
                if (lineLength > 0) {
                    if (lineLength + 1 + word.length() > 100) {
                        formatted.append(System.lineSeparator()).append("    ");
                        lineLength = 0;
                    } else {
                        formatted.append(' ');
                        lineLength++;
                    }
                }
                formatted.append(word);
                lineLength += word.length();
            }
        }
        return formatted.toString();
    }
    
    private void clearSession(String sessionId) {
    	sessionService.delete(sessionId);
    }
}
