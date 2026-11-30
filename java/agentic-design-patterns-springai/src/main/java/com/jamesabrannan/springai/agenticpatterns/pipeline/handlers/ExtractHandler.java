package com.jamesabrannan.springai.agenticpatterns.pipeline.handlers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.jamesabrannan.springai.agenticpatterns.handler.RequestHandler;

@Component
public class ExtractHandler extends RequestHandler {

    private static final Logger logger = LoggerFactory.getLogger(ExtractHandler.class);
	
	 private static final String INSTRUCTIONS = """
	            Extract the technical specifications from the following text.
	            """;
	 
	 ExtractHandler(ChatClient client){
		 super(client);
	 }
	 
	 public String handle(String request) {
		 logger.debug("Extraction instructions: {}", INSTRUCTIONS.replace("\r", "\\r").replace("\n", "\\n"));
		 logger.debug("Extraction input: {}", request.replace("\r", "\\r").replace("\n", "\\n"));
		 String response = super.handle(request, INSTRUCTIONS);
		 logger.debug("Extraction response: {}", String.valueOf(response).replace("\r", "\\r").replace("\n", "\\n"));
		 return response;
	 }

}
