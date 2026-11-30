package com.jamesabrannan.agenticpatterns.langchain4j.pipeline;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.UntypedAgent;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Runs specification extraction followed by JSON formatting as two model calls.
 *
 * @file PipelineAgent.java
 * @author James Brannan
 * @date 2026-11-30
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James A Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
public class PipelineAgent {

    private static final Logger logger = LoggerFactory.getLogger(PipelineAgent.class);
    private final UntypedAgent pipeline;

    public PipelineAgent(ChatModel model) {
        ExtractHandler extractHandler = AgenticServices.agentBuilder(ExtractHandler.class)
                .chatModel(model)
                .outputKey("specifications")
                .build();
        FormatHandler formatHandler = AgenticServices.agentBuilder(FormatHandler.class)
                .chatModel(model)
                .outputKey("json")
                .build();
        this.pipeline = AgenticServices.sequenceBuilder()
                .subAgents(extractHandler, formatHandler)
                .output(scope -> scope.readState("json"))
                .build();
    }

    public String executePipeline(String inputText) {
        logger.info("Starting sequential specification pipeline");
        String result = ((String) pipeline.invoke(Map.of("inputText", inputText))).trim();
        logger.debug("Final pipeline output: {}", result.replace("\r", "\\r").replace("\n", "\\n"));
        logger.info("Pipeline completed; generated output has not been JSON-validated");
        return result;
    }

}

