package com.jamesabrannan.agenticpatterns.mcp.server;

import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.Map;

import io.modelcontextprotocol.modern.McpSchema.BlobResourceContents;
import io.modelcontextprotocol.modern.McpSchema.GetPromptResult;
import io.modelcontextprotocol.modern.McpSchema.PromptMessage;
import io.modelcontextprotocol.modern.McpSchema.ReadResourceResult;
import io.modelcontextprotocol.modern.McpSchema.Role;
import io.modelcontextprotocol.modern.McpSchema.TextContent;
import org.springframework.ai.mcp.annotation.McpPrompt;
import org.springframework.ai.mcp.annotation.McpResource;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

/**
 * Exposes product API tools, a PDF catalog resource, and a catalog summary prompt.
 *
 * @file ProductMcpService.java
 * @author James Brannan
 * @date 2026-12-28
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James A Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Service
public class ProductMcpService {

    private final RestClient restClient;

    public ProductMcpService(@Value("${simple.api.base-url}") String baseUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                // Fixed credentials for the single-user local demonstration.
                .defaultHeaders(headers -> headers.setBasicAuth("bob", "password"))
                .build();
    }

    @McpTool(description = "Retrieve all current products from the product API")
    @PreAuthorize("hasRole('USER')")
    public String getProducts() {
        return restClient.get()
                .uri("/products")
                .retrieve()
                .body(String.class);
    }

    @McpTool(description = "Add a new product with the supplied name")
    @PreAuthorize("hasRole('USER')")
    public String addProduct(
            @McpToolParam(description = "Name of the new product", required = true) String name) {
        return restClient.post()
                .uri("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("name", name))
                .retrieve()
                .body(String.class);
    }

    @McpTool(description = "Delete a product by its ID")
    @PreAuthorize("hasRole('USER')")
    public String deleteProduct(
            @McpToolParam(description = "ID of the product to delete", required = true) Long id) {
        restClient.delete()
                .uri("/products/{id}", id)
                .retrieve()
                .toBodilessEntity();
        return "Delete request completed for product " + id;
    }

    @McpResource(uri = "products://catalog", name = "product-catalog",
            description = "Static PDF catalog of the initial sample products", mimeType = "application/pdf")
    @PreAuthorize("hasRole('USER')")
    public ReadResourceResult getProductCatalog() throws IOException {
        byte[] pdf;
        try (var input = new ClassPathResource("product-catalog.pdf").getInputStream()) {
            pdf = input.readAllBytes();
        }
        String blob = Base64.getEncoder().encodeToString(pdf);
        return ReadResourceResult.builder(List.of(
                BlobResourceContents.builder("products://catalog", blob)
                        .mimeType("application/pdf")
                        .build()))
                .build();
    }

    @McpPrompt(name = "summarize-catalog", description = "Instructions for summarizing the product catalog")
    @PreAuthorize("hasRole('USER')")
    public GetPromptResult summarizeCatalog() {
        String instruction = "Summarize the supplied product catalog in two sentences, "
                + "then list all product names.";
        return GetPromptResult.builder(List.of(
                new PromptMessage(Role.USER, TextContent.builder(instruction).build())))
                .description("Summarize the product catalog")
                .build();
    }
}
