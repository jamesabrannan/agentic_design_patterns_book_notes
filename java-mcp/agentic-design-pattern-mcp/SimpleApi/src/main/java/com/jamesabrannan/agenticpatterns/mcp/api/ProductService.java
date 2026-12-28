package com.jamesabrannan.agenticpatterns.mcp.api;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

/**
 * Retrieves, adds, and deletes products directly in H2.
 *
 * @file ProductService.java
 * @author James Brannan
 * @date 2026-12-28
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James A Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Service
public class ProductService {

    private final JdbcTemplate jdbcTemplate;

    public ProductService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PreAuthorize("hasRole('USER')")
    public List<Product> getProducts() {
        return jdbcTemplate.query("SELECT id, name FROM products ORDER BY id",
                (resultSet, rowNum) -> new Product(resultSet.getLong("id"), resultSet.getString("name")));
    }

    @PreAuthorize("hasRole('USER')")
    public Product addProduct(String name) {
        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement statement = connection.prepareStatement(
                    "INSERT INTO products (name) VALUES (?)", Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, name);
            return statement;
        }, keyHolder);
        return new Product(keyHolder.getKey().longValue(), name);
    }

    @PreAuthorize("hasRole('USER')")
    public void deleteProduct(Long id) {
        jdbcTemplate.update("DELETE FROM products WHERE id = ?", id);
    }
}
