package com.jamesabrannan.springai.agenticpatterns.pipeline.handlers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.jamesabrannan.springai.agenticpatterns.handler.RequestHandler;

@Component
public class FormatHandler extends RequestHandler {

    private static final Logger logger = LoggerFactory.getLogger(FormatHandler.class);
	
	private static final String INSTRUCTIONS = """
		    Transform the following specifications into a JSON object with
		    "cpu", "memory", and "storage" as keys.
		    Return only the JSON object.
		    Do not include Markdown code fences, explanations, or other text.
		    """;

	FormatHandler(ChatClient client){
		super(client);
	}
	
	 public String handle(String request) {
		 logger.debug("Formatting instructions: {}", INSTRUCTIONS.replace("\r", "\\r").replace("\n", "\\n"));
		 logger.debug("Formatting input: {}", request.replace("\r", "\\r").replace("\n", "\\n"));
		 String response = super.handle(request, INSTRUCTIONS);
		 logger.debug("Formatting response: {}", String.valueOf(response).replace("\r", "\\r").replace("\n", "\\n"));
		 return response;
	 }
	
}
