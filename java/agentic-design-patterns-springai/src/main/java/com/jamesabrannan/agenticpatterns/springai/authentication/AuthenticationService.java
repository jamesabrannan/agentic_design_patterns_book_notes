package com.jamesabrannan.agenticpatterns.springai.authentication;

import org.springframework.stereotype.Service;

/**
 * Validates the fictional credentials used by the command-line authentication demo.
 *
 * @file AuthenticationService.java
 * @author James Brannan
 * @date 2026-12-08
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Service
public class AuthenticationService {

    public String authenticate(String username, String password) {
        if ("alice".equals(username) && "demo-password".equals(password)) {
            return "alice";
        }
        throw new IllegalArgumentException("Invalid username or password");
    }
}
