package com.jamesabrannan.agenticpatterns.openai.pipeline;

import com.jamesabrannan.agenticpatterns.openai.provider.OpenAiTextService;
import com.jamesabrannan.agenticpatterns.openai.provider.RequestHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExtractHandler implements RequestHandler {

    private static final Logger logger = LoggerFactory.getLogger(ExtractHandler.class);
	
	 private static final String INSTRUCTIONS = """
	            Extract the technical specifications from the following text.
	            """;
	 
	 
	  private final OpenAiTextService textService;
	  
	  public ExtractHandler(OpenAiTextService textService) {
		  this.textService = textService;
	  }
	 
	 @Override
	 public String handle(String request) {
		 logger.debug("Extraction instructions: {}", INSTRUCTIONS.replace("\r", "\\r").replace("\n", "\\n"));
		 logger.debug("Extraction input: {}", request.replace("\r", "\\r").replace("\n", "\\n"));
		 String response = textService.generate(INSTRUCTIONS, request);
		 logger.debug("Extraction response: {}", response.replace("\r", "\\r").replace("\n", "\\n"));
		 return response;
	 }
}
