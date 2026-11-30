package com.jamesabrannan.agenticpatterns.openai.pipeline;

import com.jamesabrannan.agenticpatterns.openai.provider.OpenAiTextService;
import com.jamesabrannan.agenticpatterns.openai.provider.RequestHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FormatHandler implements RequestHandler {

    private static final Logger logger = LoggerFactory.getLogger(FormatHandler.class);

	private static final String INSTRUCTIONS = """
		    Transform the following specifications into a JSON object with
		    "cpu", "memory", and "storage" as keys.
		    Return only the JSON object.
		    Do not include Markdown code fences, explanations, or other text.
		    """;
	 
	  private final OpenAiTextService textService;
	  
	  public FormatHandler(OpenAiTextService textService) {
		  this.textService = textService;
	  }
	 
	 @Override
	 public String handle(String request) {
		 logger.debug("Formatting instructions: {}", INSTRUCTIONS.replace("\r", "\\r").replace("\n", "\\n"));
		 logger.debug("Formatting input: {}", request.replace("\r", "\\r").replace("\n", "\\n"));
		 String response = textService.generate(INSTRUCTIONS, request);
		 logger.debug("Formatting response: {}", response.replace("\r", "\\r").replace("\n", "\\n"));
		 return response;
	 }
}
