package com.jamesabrannan.agenticpatterns.langchain4j.tools;

import java.math.BigDecimal;

/**
 * Represents a product with its name, available quantity, and unit price.
 *
 * @file Product.java
 * @author James Brannan
 * @date 2026-12-02
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James A Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
public record Product(String name, int quantity, BigDecimal price) {
}
