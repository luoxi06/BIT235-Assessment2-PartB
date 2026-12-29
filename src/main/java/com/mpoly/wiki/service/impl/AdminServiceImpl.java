// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.service.impl;

import com.mpoly.wiki.exception.InvalidCredentialsException;
import com.mpoly.wiki.exception.InvalidInputException;
import com.mpoly.wiki.model.Admin;
import com.mpoly.wiki.repository.AdminRepository;
import com.mpoly.wiki.service.AdminService;
import com.mpoly.wiki.util.PasswordHasher;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Login and registration logic.
 *
 * The stored passwords are PBKDF2 hashes. To log in, the typed password is
 * hashed again with the salt saved in the stored value and the two hashes are
 * compared - the plain text password is never stored anywhere.
 */
@Service
public class AdminServiceImpl implements AdminService {

    private static final String GENERIC_FAILURE_MESSAGE = "Invalid username or password. Please try again.";
    private static final String EMPTY_FIELD_MESSAGE = "Please enter both a username and a password.";

    // A new username may only use letters, digits and the underscore.
    private static final Pattern USERNAME_PATTERN = Pattern.compile("[A-Za-z0-9_]{3,20}");

    private final AdminRepository adminRepository;

    public AdminServiceImpl(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @Override
    public Admin authenticate(String username, String password) throws InvalidCredentialsException {
        String cleanUsername = (username == null) ? "" : username.trim();
        String cleanPassword = (password == null) ? "" : password;

        if (cleanUsername.isEmpty() || cleanPassword.isEmpty()) {
            throw new InvalidCredentialsException(EMPTY_FIELD_MESSAGE);
        }

        String lookupUsername = cleanUsername.toLowerCase();
        Optional<Admin> found = adminRepository.findByUsername(lookupUsername);

        // Hash the typed password again and compare it with the stored hash.
        if (found.isEmpty() || !PasswordHasher.matches(cleanPassword, found.get().getPasswordHash())) {
            throw new InvalidCredentialsException(GENERIC_FAILURE_MESSAGE);
        }

        return found.get();
    }

    @Override
    public Admin register(String username, String password, String confirmPassword) throws InvalidInputException {
        String cleanUsername = (username == null) ? "" : username.trim().toLowerCase();
        String cleanPassword = (password == null) ? "" : password;

        // Server side validation: the browser checks the same rules again, but
        // they must not be trusted on their own.
        if (!USERNAME_PATTERN.matcher(cleanUsername).matches()) {
            throw new InvalidInputException(
                    "The username must be 3 to 20 characters: letters, digits or underscore only.");
        }
        if (cleanPassword.length() < 4) {
            throw new InvalidInputException("The password must be at least 4 characters long.");
        }
        if (!cleanPassword.equals(confirmPassword)) {
            throw new InvalidInputException("The two passwords do not match.");
        }
        if (adminRepository.existsByUsername(cleanUsername)) {
            throw new InvalidInputException("That username is already taken.");
        }

        // Only the hash is stored, never the password itself.
        Admin admin = new Admin(cleanUsername, PasswordHasher.hash(cleanPassword), cleanUsername);
        return adminRepository.save(admin);
    }
}
