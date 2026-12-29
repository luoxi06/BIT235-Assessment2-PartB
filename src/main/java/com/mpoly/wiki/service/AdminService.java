// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.service;

import com.mpoly.wiki.exception.InvalidCredentialsException;
import com.mpoly.wiki.exception.InvalidInputException;
import com.mpoly.wiki.model.Admin;

/**
 * Login and registration rules for wiki administrators.
 */
public interface AdminService {

    /**
     * Checks a login attempt against the hashed passwords in the repository.
     *
     * @throws InvalidCredentialsException when a field is empty, the username
     *                                     is unknown or the password is wrong
     */
    Admin authenticate(String username, String password) throws InvalidCredentialsException;

    /**
     * Creates a new admin account with a hashed password.
     *
     * @throws InvalidInputException when the username or password is not valid
     */
    Admin register(String username, String password, String confirmPassword) throws InvalidInputException;
}
