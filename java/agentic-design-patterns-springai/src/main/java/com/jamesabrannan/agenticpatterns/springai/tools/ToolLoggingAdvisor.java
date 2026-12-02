package com.jamesabrannan.agenticpatterns.springai.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.ToolCallingAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;

/**
 * Logs requested tool names and completion of model answers.
 *
 * @file ToolLoggingAdvisor.java
 * @author James Brannan
 * @date 2026-12-02
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
public class ToolLoggingAdvisor implements CallAdvisor {

    private static final Logger log = LoggerFactory.getLogger(ToolLoggingAdvisor.class);

    @Override
    public String getName() {
        return ToolLoggingAdvisor.class.getSimpleName();
    }

    @Override
    public int getOrder() {
        return ToolCallingAdvisor.DEFAULT_ORDER + 100;
    }

    @Override
    public ChatClientResponse adviseCall(ChatClientRequest request, CallAdvisorChain chain) {
        ChatClientResponse response = chain.nextCall(request);
        var modelResponse = response.chatResponse();
        if (modelResponse == null) {
            return response;
        }

        if (!modelResponse.hasToolCalls()) {
            log.info("Model returned its answer.");
        }

        for (var result : modelResponse.getResults()) {
            for (var tool : result.getOutput().getToolCalls()) {
                log.info("Model requested tool: {}", tool.name().replaceAll("[\\r\\n\\t]", " "));
            }
        }
        return response;
    }
}
