package com.jamesabrannan.agenticpatterns.springai.config;

import java.time.Duration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.customizer.McpClientCustomizer;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.session.compaction.TurnCountTrigger;
import org.springframework.ai.session.compaction.WindowCompactionStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.ai.session.DefaultSessionService;
import org.springframework.ai.session.InMemorySessionRepository;
import org.springframework.ai.session.jdbc.JdbcSessionRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;

import com.jamesabrannan.agenticpatterns.springai.tools.ToolLoggingAdvisor;

/**
 * Provides a shared ChatClient using Spring AI's auto-configured OpenAI model.
 *
 * <p>OpenAI connection settings are supplied through application.properties,
 * including the API key reference to the OPENAI_API_KEY environment variable.
 *
 * @file ChatClientConfig.java
 * @author James Brannan
 * @date 2026-11-26
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Configuration
public class ChatClientConfig {

    private static final Logger logger = LoggerFactory.getLogger(ChatClientConfig.class);

   
    
    /**
     * Builds one shared client for constructor injection into the routing handlers.
     *
     * @param builder the auto-configured chat client builder
     * @return the shared chat client
     */
    @Bean
    @Primary
    public ChatClient routingChatClient(ChatClient.Builder builder) {
        logger.debug("Creating shared routing ChatClient");
        ChatClient chatClient = builder.build();
        logger.debug("Shared routing ChatClient ready for injection");
        return chatClient;
    }

    @Bean
    public ChatClient toolChatClient(ChatClient.Builder builder) {
        logger.debug("Creating tool use ChatClient");
        ChatClient chatClient = builder.defaultAdvisors(new ToolLoggingAdvisor()).build();
        logger.debug("Tool use ChatClient ready for injection");
        return chatClient;
    }
    
    
    @Bean
    @Primary
    public SessionService sessionService() {
        return DefaultSessionService.builder()
                .sessionRepository(InMemorySessionRepository.builder().build())
                .build();
    }

	@Bean
	public ChatClient simpleMemoryChatClient(ChatClient.Builder builder,
            @Qualifier("sessionService") SessionService sessionService) {

	    return builder
	            .defaultAdvisors(SessionAdvisors.builder(sessionService)
	                    .compaction(
	                            new TurnCountTrigger(20),
	                            WindowCompactionStrategy.builder()
	                                    .lastTurns(10)
	                                    .build())
	                    .build())
	            .build();
	}

   @Bean
    public SessionService h2SessionService(JdbcSessionRepository repository,  @Value("${spring.ai.session.time-to-live:10d}") Duration timeToLive) {
        return DefaultSessionService.builder()
                .sessionRepository(repository)
                .defaultTimeToLive(timeToLive)
                .build();
    }

    @Bean
    public ChatClient h2MemoryChatClient(ChatClient.Builder builder,
            @Qualifier("h2SessionService") SessionService sessionService) {
        return builder
                .defaultAdvisors(new ToolLoggingAdvisor())
                .defaultAdvisors(SessionAdvisors.builder(sessionService)
                        .compaction(new TurnCountTrigger(20),
                                WindowCompactionStrategy.builder().lastTurns(10).build())
                        .build())
                .build();
    }
}
