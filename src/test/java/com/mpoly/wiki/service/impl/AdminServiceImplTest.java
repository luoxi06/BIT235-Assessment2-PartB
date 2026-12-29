// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.service.impl;

import com.mpoly.wiki.exception.InvalidCredentialsException;
import com.mpoly.wiki.exception.InvalidInputException;
import com.mpoly.wiki.model.Admin;
import com.mpoly.wiki.repository.InMemoryAdminRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for the login and registration rules.
 */
class AdminServiceImplTest {

    private InMemoryAdminRepository repository;
    private AdminServiceImpl adminService;

    @BeforeEach
    void setUp() {
        repository = new InMemoryAdminRepository();
        adminService = new AdminServiceImpl(repository);
    }

    @Test
    void theAdminFromPartAIsAccepted() throws InvalidCredentialsException {
        Admin admin = adminService.authenticate("huangchenhang", "123");
        assertEquals("huangchenhang", admin.getUsername());
    }

    @Test
    void theTestAccountFromTheBriefIsAccepted() throws InvalidCredentialsException {
        // The brief asks for an admin with username 1 and password 1.
        Admin admin = adminService.authenticate("1", "1");
        assertEquals("1", admin.getUsername());
    }

    @Test
    void storedPasswordsAreHashesNotPlainText() {
        Admin admin = repository.findByUsername("huangchenhang").orElseThrow();
        assertNotEquals("123", admin.getPasswordHash());
        assertTrue(admin.getPasswordHash().startsWith("65536:"));
        assertFalse(admin.getPasswordHash().equals("1"));
    }

    @Test
    void wrongPasswordIsRejected() {
        assertThrows(InvalidCredentialsException.class,
                () -> adminService.authenticate("huangchenhang", "wrong"));
    }

    @Test
    void unknownUsernameIsRejected() {
        assertThrows(InvalidCredentialsException.class,
                () -> adminService.authenticate("nobody", "123"));
    }

    @Test
    void blankFieldsAreRejected() {
        assertThrows(InvalidCredentialsException.class, () -> adminService.authenticate("  ", ""));
    }

    @Test
    void registrationStoresAHashAndTheNewAdminCanLogIn() throws Exception {
        Admin created = adminService.register("newadmin", "secret", "secret");

        assertEquals("newadmin", created.getUsername());
        assertNotEquals("secret", created.getPasswordHash());
        assertTrue(created.getPasswordHash().startsWith("65536:"));

        Admin loggedIn = adminService.authenticate("newadmin", "secret");
        assertNotNull(loggedIn);
        assertEquals("newadmin", loggedIn.getUsername());
    }

    @Test
    void registrationRejectsMismatchedOrShortPasswords() {
        assertThrows(InvalidInputException.class,
                () -> adminService.register("newadmin", "secret", "other"));
        assertThrows(InvalidInputException.class,
                () -> adminService.register("newadmin", "abc", "abc"));
        assertThrows(InvalidInputException.class,
                () -> adminService.register("ab", "secret", "secret"));
    }

    @Test
    void registrationRejectsATakenUsername() {
        assertThrows(InvalidInputException.class,
                () -> adminService.register("huangchenhang", "secret", "secret"));
    }
}
