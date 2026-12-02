package com.jamesabrannan.agenticpatterns.springai.pipeline;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.databind.json.JsonMapper;

/**
 * Runs the pipeline example and displays its formatted JSON output.
 *
 * @file PipelineExampleService.java
 * @author James Brannan
 * @date 2026-11-30
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Service
public class PipelineExampleService {

    private static final Logger logger = LoggerFactory.getLogger(PipelineExampleService.class);
	
	private final PipelineAgent agent;
	
	PipelineExampleService(PipelineAgent agent){
		this.agent = agent;
		logger.debug("Pipeline example service initialized; pipeline has not been executed");
	}
	
	public void runExample() {
		String result = agent.executePipeline();
		JsonMapper mapper = JsonMapper.builder().build();
		String prettyJson = mapper.writerWithDefaultPrettyPrinter()
				.writeValueAsString(mapper.readTree(result));
		System.out.println("Final JSON output:");
		System.out.println(prettyJson);
	}

}
