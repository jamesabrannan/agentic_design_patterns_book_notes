package com.jamesabrannan.agenticpatterns.springai.tools;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 * Retrieves orders grouped by product using JdbcTemplate.
 *
 * @file OrderRepository.java
 * @author James Brannan
 * @date 2026-12-02
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Repository
public class OrderRepository {

    private final JdbcTemplate jdbcTemplate;

    public OrderRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<ProductOrders> findAllGroupedByProduct() {
        return jdbcTemplate.query("""
                SELECT p.id AS product_id, p.name AS product_name,
                       COUNT(*) AS order_count,
                       SUM(o.quantity) AS total_quantity,
                       SUM(o.quantity * o.unit_price) AS total_amount
                FROM Orders o
                JOIN Products p ON p.id = o.product_id
                GROUP BY p.id, p.name
                ORDER BY p.name
                """, (rs, rowNum) -> new ProductOrders(
                        rs.getLong("product_id"),
                        rs.getString("product_name"),
                        rs.getLong("order_count"),
                        rs.getLong("total_quantity"),
                        rs.getBigDecimal("total_amount")));
    }
}
