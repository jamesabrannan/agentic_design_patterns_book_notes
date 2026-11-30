package com.jamesabrannan.agenticpatterns.openai.pipeline;

import com.jamesabrannan.agenticpatterns.openai.provider.OpenAiTextService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PipelineAgent {

    private static final Logger logger = LoggerFactory.getLogger(PipelineAgent.class);
	
	 private static final String inputText = """
			    Experience the power to take on your day with a laptop built around a
			    3.5 GHz octa-core processor and 16GB of RAM. Whether you’re moving between
			    work projects, browsing your favorite sites, or enjoying your downtime,
			    this combination puts capable performance at your fingertips.

			    A spacious 1TB NVMe SSD gives you room for your documents, photos,
			    applications, and media, along with fast access to the files you need.
			    From your first task of the morning to your next creative project,
			    this laptop brings processing power, memory, and storage together
			    to help you keep moving.
			    """;
	
	private final ExtractHandler extractHandler;
	private final FormatHandler formatHandler;
	
	PipelineAgent(OpenAiTextService textService){
		extractHandler = new ExtractHandler(textService);
		formatHandler = new FormatHandler(textService);
	}
	
    public String executePipeline() {
        logger.info("Pipeline stage: {}", "extract specifications");
        String response = extractHandler.handle(inputText).trim();
        logger.info("Extraction stage completed");
        logger.info("Pipeline stage: {}", "format specifications as JSON");
        response = formatHandler.handle(response).trim();
        logger.info("Formatting stage completed");
        logger.info("Pipeline completed; generated output has not been JSON-validated");
        return response;
    }
	
}
