// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for the password hashing helper.
 */
class PasswordHasherTest {

    @Test
    void samePasswordGetsDifferentHashesBecauseOfTheSalt() {
        String first = PasswordHasher.hash("123");
        String second = PasswordHasher.hash("123");

        // Random salt: the two stored strings must not be equal.
        assertNotEquals(first, second);
        // Both still match the original password.
        assertTrue(PasswordHasher.matches("123", first));
        assertTrue(PasswordHasher.matches("123", second));
    }

    @Test
    void theStoredValueIsAHashNotThePlainPassword() {
        String stored = PasswordHasher.hash("123");
        // Format: iterations:salt:hash, and the stored value is not the plain password.
        assertTrue(stored.split(":").length == 3);
        assertTrue(stored.startsWith("65536:"));
        assertNotEquals("123", stored);
    }

    @Test
    void wrongPasswordDoesNotMatch() {
        String stored = PasswordHasher.hash("123");
        assertFalse(PasswordHasher.matches("124", stored));
        assertFalse(PasswordHasher.matches("", stored));
        assertFalse(PasswordHasher.matches(null, stored));
    }
}
