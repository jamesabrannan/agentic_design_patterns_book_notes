package com.jamesabrannan.agenticpatterns.springai.tools;

import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.function.FunctionToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Registers a tool callback for retrieving all products from the database.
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
@Configuration
public class ProductTools {

    @Bean
    public ToolCallback productsToolCallback(ProductRepository repository) {
        return FunctionToolCallback.builder("getAllProducts", repository::findAll)
                .description("""
                        Get all products from the database, including
                        each product's name, quantity, and price.
                        """)
                .build();
    }
}
