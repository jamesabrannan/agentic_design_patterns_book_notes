package com.jamesabrannan.agenticpatterns.springai.tools;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Represents an individual product order.
 *
 * @file Order.java
 * @author James Brannan
 * @date 2026-12-02
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
public record Order(long id, long productId, LocalDate orderDate,
        int quantity, BigDecimal unitPrice) {
}
