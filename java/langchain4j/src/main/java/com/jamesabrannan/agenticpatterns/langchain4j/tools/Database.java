package com.jamesabrannan.agenticpatterns.langchain4j.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Creates a SQLite database from the schema and sample data and opens JDBC connections.
 *
 * @file Database.java
 * @author James Brannan
 * @date 2026-12-02
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James A Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
public class Database {

    private static final Logger logger = LoggerFactory.getLogger(Database.class);

    private final String url;

    public Database(Path databaseFile) throws IOException, SQLException {
        Path file = databaseFile.toAbsolutePath();
        Files.createDirectories(file.getParent());
        url = "jdbc:sqlite:" + file;
        try (Connection connection = openConnection()) {
            executeScript(connection, "/schema.sql");
            executeScript(connection, "/data.sql");
        }
        logger.info("SQLite schema and sample data initialized");
    }

    public Connection openConnection() throws SQLException {
        Connection connection = DriverManager.getConnection(url);
        try (var statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys=ON");
        } catch (SQLException exception) {
            connection.close();
            throw exception;
        }
        return connection;
    }

    private void executeScript(Connection connection, String resource) throws IOException, SQLException {
        try (var input = Database.class.getResourceAsStream(resource);
             var statement = connection.createStatement()) {
            String script = new String(input.readAllBytes(), StandardCharsets.UTF_8);
            for (String sql : script.split(";")) {
                if (!sql.isBlank()) {
                    statement.execute(sql);
                }
            }
        }
    }
}
