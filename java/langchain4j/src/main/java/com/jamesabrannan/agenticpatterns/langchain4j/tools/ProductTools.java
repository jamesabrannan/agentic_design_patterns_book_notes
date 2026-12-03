package com.jamesabrannan.agenticpatterns.langchain4j.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

import dev.langchain4j.agent.tool.Tool;

/**
 * Exposes products through an annotated tool method that calls the repository.
 *
 * @file ProductTools.java
 * @author James Brannan
 * @date 2026-12-02
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */

public class ProductTools {

    private static final Logger logger = LoggerFactory.getLogger(ProductTools.class);

    private final ProductRepository repository;

    public ProductTools(ProductRepository repository) {
        this.repository = repository;
    }

    @Tool("""
            Get all products from the database, including
            each product's name, quantity, and price.
            """)
    public List<Product> getAllProducts() {
        logger.info("Tool requested: getAllProducts");
        return repository.findAll();
    }
}
