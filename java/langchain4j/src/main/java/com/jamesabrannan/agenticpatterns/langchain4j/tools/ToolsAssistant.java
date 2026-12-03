package com.jamesabrannan.agenticpatterns.langchain4j.tools;

import dev.langchain4j.service.SystemMessage;

/**
 * Defines the AI service that requests product and order reports using registered tools.
 *
 * @file ToolsAssistant.java
 * @author James Brannan
 * @date 2026-12-02
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James A Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
public interface ToolsAssistant {
	
    @SystemMessage(ToolsExample.SYSTEM_PROMPT)
    String chat(String userMessage);

}
