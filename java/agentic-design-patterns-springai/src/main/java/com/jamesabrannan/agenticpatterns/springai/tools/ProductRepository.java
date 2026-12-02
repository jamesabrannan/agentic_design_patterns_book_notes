package com.jamesabrannan.agenticpatterns.springai.tools;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 * Retrieves products from the database using JdbcTemplate.
 *
 * @file ProductRepository.java
 * @author James Brannan
 * @date 2026-12-02
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Repository
public class ProductRepository {

    private final JdbcTemplate jdbcTemplate;

    public ProductRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Product> findAll() {
        return jdbcTemplate.query(
                "SELECT name, quantity, price FROM Products ORDER BY name",
                (rs, rowNum) -> new Product(
                        rs.getString("name"),
                        rs.getInt("quantity"),
                        rs.getBigDecimal("price")));
    }
}
