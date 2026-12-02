package com.jamesabrannan.agenticpatterns.springai.tools;

import java.util.List;

import org.springframework.ai.tool.annotation.Tool;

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

    private final OrderRepository repository;

    public OrderTools(OrderRepository repository) {
        this.repository = repository;
    }

    @Tool(description = """
            Get order summaries grouped by product, including each product's ID,
            name, order count, total quantity, and total amount.
            Products are sorted by name.
            Only products with orders are included.
            """)
    public List<ProductOrders> getOrdersGroupedByProduct() {
        return repository.findAllGroupedByProduct();
    }
}
