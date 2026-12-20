package com.jamesabrannan.agenticpatterns.springai.mcp;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;

import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.client.transport.HttpClientStreamableHttpTransport;

/**
 * Answers chat requests about the configured Google Drive folder using MCP tools.
 *
 * @file GoogleDriveMcpExampleService.java
 * @author James Brannan
 * @date 2026-12-18
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Service
public class GoogleDriveMcpExampleService {

    private static final String SYSTEM_PROMPT = """
            You are a read-only Google Drive assistant for the folder with ID %s.
            Use the Google Drive tools to answer the user's request about that folder.
            When listing the folder, include files and subfolders directly inside it and follow all result pages.
            Use metadata only. Report any tool failure or incomplete listing clearly.
            """;

    private static final String LIST_FOLDER_REQUEST = "List all files and subfolders in this folder.";

    private final ChatClient chatClient;
    private final Environment environment;

    public GoogleDriveMcpExampleService(ChatClient chatClient, Environment environment) {
        this.chatClient = chatClient;
        this.environment = environment;
    }

    public String runExample() throws IOException {
        String folderId = environment.getRequiredProperty("demo.google-drive.folder-id").strip();
        if (!folderId.matches("[A-Za-z0-9_-]+")) {
            throw new IllegalArgumentException("Set GOOGLE_DRIVE_FOLDER_ID to a Drive folder ID.");
        }

        Credential credential = authorize();
        HttpClientStreamableHttpTransport transport = HttpClientStreamableHttpTransport
                .builder(environment.getRequiredProperty("demo.google-drive.url"))
                .endpoint(environment.getRequiredProperty("demo.google-drive.endpoint"))
                .addHttpRequestCustomizer((request, method, uri, body, context) ->
                        request.setHeader("Authorization", "Bearer " + accessToken(credential)))
                .build();

        try (McpSyncClient driveClient = McpClient.sync(transport).build()) {
            driveClient.initialize();
            SyncMcpToolCallbackProvider driveTools = SyncMcpToolCallbackProvider.builder()
                    .addMcpClient(driveClient)
                    .build();
            return chatClient.prompt()
                    .system(SYSTEM_PROMPT.formatted(folderId))
                    .user(LIST_FOLDER_REQUEST)
                    .tools(driveTools)
                    .call()
                    .content();
        }
    }

    private Credential authorize() throws IOException {
        String clientId = environment.getRequiredProperty("demo.google-drive.client-id");
        String clientSecret = environment.getRequiredProperty("demo.google-drive.client-secret");
        String scope = environment.getRequiredProperty("demo.google-drive.scope");
        Path credentialsDirectory = Path.of(System.getProperty("user.home"), ".agenticpatterns", "google-drive");

        GoogleAuthorizationCodeFlow.Builder flow = new GoogleAuthorizationCodeFlow.Builder(
                new NetHttpTransport(), GsonFactory.getDefaultInstance(), clientId, clientSecret, List.of(scope))
                .setDataStoreFactory(new FileDataStoreFactory(credentialsDirectory.toFile()))
                .setAccessType("offline");
        flow.enablePKCE();

        LocalServerReceiver receiver = new LocalServerReceiver.Builder().setHost("127.0.0.1").build();
        return new AuthorizationCodeInstalledApp(flow.build(), receiver).authorize(clientId + " " + scope);
    }

    private String accessToken(Credential credential) {
        synchronized (credential) {
            Long expiresIn = credential.getExpiresInSeconds();
            if (credential.getAccessToken() == null || (expiresIn != null && expiresIn <= 60)) {
                try {
                    if (!credential.refreshToken()) {
                        throw new IllegalStateException("Google Drive did not provide a refresh token.");
                    }
                }
                catch (IOException e) {
                    throw new UncheckedIOException("Could not refresh Google Drive authorization.", e);
                }
            }
            return credential.getAccessToken();
        }
    }
}
