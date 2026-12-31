# Agentic Design Patterns — Study Notes and Examples

This repository contains personal study notes and demonstration applications inspired by Antonio Gulli's *Agentic Design Patterns: A Hands-On Guide to Building Intelligent Systems*. The examples explore routing, pipelines, tool use, conversation memory, and MCP using Java and n8n.

These are small learning and blog examples. Setup requirements and completeness vary by project.

## Projects

| Location | Contents |
| --- | --- |
| [Java examples](java/pom.xml) | Maven aggregator for the LangChain4j, official OpenAI Java SDK, and Spring AI examples |
| [LangChain4j](java/langchain4j) | Routing, extraction and formatting pipelines, and product and order tools |
| [OpenAI Java SDK](java/openai) | Routing and pipeline examples using the official SDK |
| [Spring AI](java/agentic-design-patterns-springai) | Routing, pipelines, tool use, in-memory and H2 conversation sessions, and a Google Drive MCP client example |
| [MCP demonstration](java-mcp/agentic-design-pattern-mcp/README.MD) | Separate Spring AI client, MCP server, and product API applications, also used by an n8n workflow. See its README for setup and details. |
| [n8n workflows](n8n/workflows) | Importable routing, pipeline, tool use, memory, reporting, and MCP examples |
| [Blog assets](blog-posts) | Supporting examples and illustrations for the articles |
| [Shared resources](resources) | Supporting files used by the demonstrations |

The [Python notebooks](python/chapter_notebooks) are reference material for studying the book's examples.

## Java examples

The [Java aggregator](java/pom.xml) groups three projects. The separate MCP demonstration has its own parent POM outside this aggregator.

### LangChain4j and OpenAI Java SDK

Both projects contain routing and pipeline console examples. Routing classifies a request and selects a booking, information, or unclear-request handler. The pipeline extracts information and formats it in a subsequent step. Booking responses are demonstrations rather than real reservations.

The LangChain4j project also contains a tool example with product and order operations and document generation. Browse the [LangChain4j source packages](java/langchain4j/src/main/java/com/jamesabrannan/agenticpatterns/langchain4j) and [OpenAI source packages](java/openai/src/main/java/com/jamesabrannan/agenticpatterns/openai) for the entry points and implementations.

### Spring AI

[AgenticpatternsApplication](java/agentic-design-patterns-springai/src/main/java/com/jamesabrannan/agenticpatterns/springai/AgenticpatternsApplication.java) selects an example using a program argument:

| Argument | Example |
| --- | --- |
| `ROUTING` | Classify a request and select its handler |
| `PIPELINE` | Extract and format information in sequence |
| `TOOLS` | Make product and order tools available to the model |
| `MEMORY` | Retain conversation context using in-memory sessions |
| `H2MEMORY false` | Use file-backed H2 conversation sessions with the runner's required second argument |
| `MCP` | Access Google Drive through an MCP client with Google OAuth authorization |

From `java/agentic-design-patterns-springai`, for example:

```powershell
mvn spring-boot:run "-Dspring-boot.run.arguments=ROUTING"
```

The `H2MEMORY` runner currently uses `Boolean.getBoolean(args[1])`, which reads a JVM system property rather than parsing a Boolean literal. Do not assume that supplying `true` alone resets a session.

The [Spring configuration](java/agentic-design-patterns-springai/src/main/resources/application.properties) uses a file-backed H2 database for tools and persistent sessions. The same configuration references Google client ID, client secret, and folder ID environment variables; supply the referenced settings when starting this module. Running the Google Drive example also requires authorization from a Google account.

The Java projects target Java 17. Model examples require `OPENAI_API_KEY` in the process environment and make live model requests. Check each project's configuration before running it; model names, database paths, and supporting services vary. A `.env` file is not automatically loaded by every Java entry point.

## n8n workflows

Import the JSON files into n8n and select your own credentials. Some exports contain one workflow; others contain a list of workflows.

| Workflow | Purpose |
| --- | --- |
| [Routing](n8n/workflows/routing-example-workflow.json) | Classify requests, select instructions, generate a response, and write the result to a file |
| [Pipeline](n8n/workflows/pipeline-example-workflow.json) | Extract specifications and format structured output |
| [Tools](n8n/workflows/tools-example-workflow.json) | Product and order operations using model output and SQLite nodes |
| [Tools with an AI Agent](<n8n/workflows/Tools Example Workflow Agent.json>) | An agent with SQL tools and report generation |
| [Report generation](n8n/workflows/pdf-rtf-report-workflow.json) | Generate and save PDF and RTF reports |
| [Simple Memory](n8n/workflows/simple-memory-example-workflow.json) | Conversation context with Simple Memory nodes |
| [PostgreSQL memory](n8n/workflows/postgres-chat-memory-example-workflow.json) | Conversation context with Postgres Chat Memory nodes |
| [MCP client](n8n/workflows/mcp-client-example-workflow.json) | An agent that uses the product MCP tools; see the [MCP README](java-mcp/agentic-design-pattern-mcp/README.MD) |

The [routing walkthrough](n8n/routing-pattern.md) provides additional routing notes. SQL, reporting, and PostgreSQL examples need their corresponding files, nodes, credentials, or services; importing JSON alone does not provision them.

The [Compose configuration](n8n/compose.yml) starts n8n and mounts its state, output directory, and shared resources. Create the referenced `n8n/.env` file with the settings required by your examples. From `n8n`:

```powershell
docker compose up -d
```

Open [n8n locally](http://localhost:5678). The current Compose service uses host networking. On Docker Desktop, enable its host networking feature before using this configuration. Its mounts map `n8n/storage/n8n` to `/home/node/.n8n`, `n8n/storage/files` to `/files/output`, and `resources` to `/files/resources`.

Model workflows make live API requests. Workflows with SQL or file nodes can also change their backing data or write output files.

## Blog articles

- [Routing Using Java](https://constructedtruth.com/2026/11/29/agentic-design-patterns-using-java-routing-pattern/)
- [Routing Using n8n](https://constructedtruth.com/2026/11/29/agentic-design-patterns-using-n8n-routing-pattern/)
- [The Pipeline Pattern Using Java and n8n](https://constructedtruth.com/2026/12/01/agentic-design-patterns-using-java-and-n8n-pipeline-pattern/)
- [Tool Use Using n8n](https://constructedtruth.com/2026/12/03/agentic-design-patterns-tool-use-pattern-using-n8n/)
- [Tool Use with Spring AI](https://constructedtruth.com/2026/12/20/agentic-design-patterns-tool-use-using-spring-ai/)
- [Memory Management Using n8n](https://constructedtruth.com/2026/12/22/agentic-design-patterns-memory-using-n8n/)
- [Memory Management with Spring AI](https://constructedtruth.com/2026/12/26/agentic-design-patterns-memory-management-with-spring-ai/)

## About the book

See the [publisher's description](https://link.springer.com/book/10.1007/978-3-032-01402-3), [Antonio Gulli's author page](https://www.goodreads.com/author/show/8385172.Antonio_Gulli), and [Amazon listing](https://www.amazon.com/Agentic-Design-Patterns-Hands-Intelligent/dp/3032014018/).

These notes and examples are an independent study project. They will evolve as the patterns are explored and the demonstrations are revised.

> **Note:** This document was generated by Codex.
