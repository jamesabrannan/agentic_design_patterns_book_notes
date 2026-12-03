package com.jamesabrannan.agenticpatterns.langchain4j.tools;

import java.math.BigDecimal;

/**
 * Represents order counts, quantities, and amounts grouped by product.
 *
 * @file ProductOrders.java
 * @author James Brannan
 * @date 2026-12-02
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James A Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
public record ProductOrders(long productId, String productName,
        long orderCount, long totalQuantity, BigDecimal totalAmount) {
}
