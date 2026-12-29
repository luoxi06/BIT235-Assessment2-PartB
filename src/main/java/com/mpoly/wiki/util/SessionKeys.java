// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.util;

/**
 * Names of the values kept in the HTTP session.
 */
public final class SessionKeys {

    // The Admin object stored after a successful login. When this attribute is
    // missing the visitor is a guest and the admin area is closed.
    public static final String LOGGED_IN_ADMIN = "loggedInAdmin";

    private SessionKeys() {
    }
}
