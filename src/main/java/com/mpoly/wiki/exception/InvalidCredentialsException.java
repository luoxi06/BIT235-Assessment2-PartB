// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.exception;

/**
 * Thrown by AdminService when a username or password is not acceptable.
 */
public class InvalidCredentialsException extends Exception {

    public InvalidCredentialsException(String message) {
        super(message);
    }
}
