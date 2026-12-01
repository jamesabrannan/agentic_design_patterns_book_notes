package com.jamesabrannan.agenticpatterns.openai.pipeline;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.jamesabrannan.agenticpatterns.openai.provider.OpenAiTextService;
import com.jamesabrannan.agenticpatterns.openai.provider.ProviderModelSettings;
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;

public class PipelineExample {
	
	private static final Logger logger = LoggerFactory.getLogger(PipelineExample.class);

	public static void main(String[] args) throws JsonProcessingException {
		
		OpenAIClient client = OpenAIOkHttpClient.fromEnv();
		
		 try {
			 logger.info("Running prompt-chaining example with model {}", ProviderModelSettings.MODEL_NAME);
			 OpenAiTextService textService =
	                    new OpenAiTextService(client, ProviderModelSettings.MODEL_NAME);
			 
			 PipelineAgent agent = new PipelineAgent(textService);
			 String jsonString = agent.executePipeline();
			 logger.debug("Final pipeline output: {}", jsonString.replace("\r", "\\r").replace("\n", "\\n"));
			 JsonMapper mapper = JsonMapper.builder().build();
			 String prettyJson = mapper.writerWithDefaultPrettyPrinter()
					 .writeValueAsString(mapper.readTree(jsonString));
			 System.out.println("Final JSON output:");
			 System.out.println(prettyJson);
			 logger.info("Prompt-chaining example completed");
			 				 
		 } finally {
			 client.close();
		 }

	}

}
