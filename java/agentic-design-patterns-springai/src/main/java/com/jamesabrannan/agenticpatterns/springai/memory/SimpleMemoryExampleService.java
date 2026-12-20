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
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class SimpleMemoryExampleService {

	private static final Logger logger = LoggerFactory.getLogger(SimpleMemoryExampleService.class);
	private final ChatClient simpleMemoryChatClient;
	private final SessionService sessionService;

	public SimpleMemoryExampleService(@Qualifier("simpleMemoryChatClient") ChatClient memoryChatClient,
            @Qualifier("sessionService") SessionService sessionService) {
		this.simpleMemoryChatClient = memoryChatClient;
		this.sessionService = sessionService;
	}
	
	private String systemPrompt = """
	        You are a spaceflight historian writing for an aerospace engineer.
	        Discuss only space exploration, spacecraft, launch vehicles,
	        mission preparation, and the people directly involved.

	        Interpret the requested date as a snapshot of spaceflight activity
	        at that time. You may discuss preparations for upcoming missions,
	        but distinguish those from events occurring on the exact date.

	        Exclude unrelated political, military, musical, and cultural history.
	        If you lack reliable information, say so rather than inventing details.
	        """;
	
	private final String userPromptOne = """
	        Tell me everything you know about history for October 1,
	        1968 in a paragraph and do not ask further questions.
	        """;
	
	private final String userPromptTwo = "Where is the capital of Brazil?";
	
	private final String userPromptThree = """
	        Summarize very briefly what you just discussed about history for October 1, 1968.
	        Do not invent information. Use only the conversation history.
	        """;

	
	
	
	public void runExample(String authenticatedUserId) {
		String sessionId = sessionService.create(CreateSessionRequest.builder()
				.id(UUID.randomUUID().toString())
				.metadata(SessionAttributes.PRINCIPAL_NAME, authenticatedUserId)
				.build()).id();
		
		String response = simpleMemoryChatClient.prompt()
				.user(userPromptOne)
				.system(systemPrompt)
				.advisors(SessionAdvisors.session(sessionId))
				.call()
				.content();
		logger.info("First chat response: {}", response);
		
		response = simpleMemoryChatClient.prompt()
				.user(userPromptTwo)
				.system(systemPrompt)
				.advisors(SessionAdvisors.session(sessionId))
				.call()
				.content();
		logger.info("Second chat response: {}", response);
		
		
		response = simpleMemoryChatClient.prompt()
				.user(userPromptThree)
				.system(systemPrompt)
				.advisors(SessionAdvisors.session(sessionId))
				.call()
				.content();
		logger.info("Third chat response: {}", response);
	
	}
}
