package com.jamesabrannan.agenticpatterns.langchain4j.pipeline;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

/**
 * Performs the extraction stage using a shared LangChain4j chat model.
 *
 * @file ExtractHandler.java
 * @author James Brannan
 * @date 2026-11-30
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James A Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
public interface ExtractHandler {

    String INSTRUCTIONS = """
            Extract the technical specifications from the following text.
            """;

    @Agent("Extracts technical specifications")
    @SystemMessage(INSTRUCTIONS)
    @UserMessage("{{inputText}}")
    String handle(@V("inputText") String request);
}

