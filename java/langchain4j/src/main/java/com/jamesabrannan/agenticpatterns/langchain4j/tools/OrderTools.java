package com.jamesabrannan.agenticpatterns.langchain4j.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

import dev.langchain4j.agent.tool.Tool;

/**
 * Exposes orders grouped by product through an annotated tool method.
 *
 * @file OrderTools.java
 * @author James Brannan
 * @date 2026-12-02
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
public class OrderTools {

    private static final Logger logger = LoggerFactory.getLogger(OrderTools.class);

    private final OrderRepository repository;

    public OrderTools(OrderRepository repository) {
        this.repository = repository;
    }

    @Tool("""
            Get order summaries grouped by product, including each product's ID,
            name, order count, total quantity, and total amount.
            Products are sorted by name.
            Only products with orders are included.
            """)
    public List<ProductOrders> getOrdersGroupedByProduct() {
        logger.info("Tool requested: getOrdersGroupedByProduct");
        return repository.findAllGroupedByProduct();
    }
}
