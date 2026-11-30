package com.jamesabrannan.agenticpatterns.langchain4j.pipeline;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

/**
 * Performs the formatting stage using a shared LangChain4j chat model.
 *
 * @file FormatHandler.java
 * @author James Brannan
 * @date 2026-11-30
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James A Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
public interface FormatHandler {

    String INSTRUCTIONS = """
            Transform the following specifications into a JSON object with
            "cpu", "memory", and "storage" as keys.
            Return only the JSON object.
            Do not include Markdown code fences, explanations, or other text.
            """;

    @Agent("Formats extracted specifications as JSON")
    @SystemMessage(INSTRUCTIONS)
    @UserMessage("{{specifications}}")
    String handle(@V("specifications") String specifications);
}

