// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.model;

/**
 * One administrator account.
 *
 * The password is never kept in plain text. passwordHash holds a PBKDF2 hash
 * produced by PasswordHasher, and the login check compares against that hash.
 */
public class Admin {

    // Login name, always stored in lower case.
    private final String username;

    // PBKDF2 hash in the form "iterations:salt:hash".
    private final String passwordHash;

    // Friendly name shown in the navigation bar when this admin is signed in.
    private final String displayName;

    public Admin(String username, String passwordHash, String displayName) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.displayName = displayName;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getDisplayName() {
        return displayName;
    }
}
