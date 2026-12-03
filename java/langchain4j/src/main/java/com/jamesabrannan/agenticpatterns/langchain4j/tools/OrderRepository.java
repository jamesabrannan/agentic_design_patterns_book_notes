package com.jamesabrannan.agenticpatterns.langchain4j.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


/**
 * Retrieves order summaries grouped by product using plain JDBC.
 *
 * @file OrderRepository.java
 * @author James Brannan
 * @date 2026-12-02
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James A Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
public class OrderRepository {

    private static final Logger logger = LoggerFactory.getLogger(OrderRepository.class);

    private final Database database;

    public OrderRepository(Database database) {
        this.database = database;
    }

    public List<ProductOrders> findAllGroupedByProduct() {
        List<ProductOrders> orders = new ArrayList<>();
        String sql = """
                SELECT p.id AS product_id, p.name AS product_name,
                       COUNT(*) AS order_count,
                       SUM(o.quantity) AS total_quantity,
                       SUM(o.quantity * o.unit_price) AS total_amount
                FROM Orders o
                JOIN Products p ON p.id = o.product_id
                GROUP BY p.id, p.name
                ORDER BY p.name
                """;
        try (var connection = database.openConnection();
             var statement = connection.createStatement();
             var results = statement.executeQuery(sql)) {
            while (results.next()) {
                orders.add(new ProductOrders(results.getLong("product_id"),
                        results.getString("product_name"), results.getLong("order_count"),
                        results.getLong("total_quantity"), results.getBigDecimal("total_amount")));
            }
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to retrieve order summaries", exception);
        }
        logger.debug("Retrieved {} product order summaries", orders.size());
        return orders;
    }
}
