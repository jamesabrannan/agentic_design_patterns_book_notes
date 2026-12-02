package com.jamesabrannan.agenticpatterns.springai.routing.handlers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Defines the supported request categories for the routing example.
 *
 * @file RequestCategory.java
 * @author James Brannan
 * @date 2026-11-26
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
public enum RequestCategory {
    BOOKING,
    INFO,
    UNCLEAR;

    private static final Logger logger = LoggerFactory.getLogger(RequestCategory.class);

    static {
        logger.debug("Available routing categories: {}", (Object) values());
    }
}
