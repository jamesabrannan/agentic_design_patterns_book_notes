package com.jamesabrannan.agenticpatterns.langchain4j.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Retrieves products using plain JDBC for use by tool classes.
 *
 * @file ProductRepository.java
 * @author James Brannan
 * @date 2026-12-02
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James A Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
public class ProductRepository {

    private static final Logger logger = LoggerFactory.getLogger(ProductRepository.class);

    private final Database database;

    public ProductRepository(Database database) {
        this.database = database;
    }

    public List<Product> findAll() {
        List<Product> products = new ArrayList<>();
        try (var connection = database.openConnection();
             var statement = connection.createStatement();
             var results = statement.executeQuery(
                     "SELECT name, quantity, price FROM Products ORDER BY name")) {
            while (results.next()) {
                products.add(new Product(results.getString("name"),
                        results.getInt("quantity"), results.getBigDecimal("price")));
            }
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to retrieve products", exception);
        }
        logger.debug("Retrieved {} products", products.size());
        return products;
    }
}
