// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.util;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

/**
 * Small password hashing helper.
 *
 * Plain text passwords are never stored. hash() turns a password into a
 * salted PBKDF2-HMAC-SHA256 hash, written as "iterations:salt:hash". The salt
 * is random for every account, so two accounts with the same password get
 * different hashes. matches() re-hashes the typed password with the stored
 * salt and compares the result with MessageDigest.isEqual.
 */
public final class PasswordHasher {

    // PBKDF2 is deliberately slow (many rounds), which makes guessing harder.
    private static final int ITERATIONS = 65536;

    // Length of the derived hash in bits.
    private static final int KEY_LENGTH = 256;

    // Length of the random salt in bytes.
    private static final int SALT_BYTES = 16;

    private static final String ALGORITHM = "PBKDF2WithHmacSHA256";
    private static final SecureRandom RANDOM = new SecureRandom();

    private PasswordHasher() {
    }

    /**
     * Hashes a password with a fresh random salt.
     *
     * @param password the plain text password to protect
     * @return "iterations:salt:hash" (salt and hash are Base64 text)
     */
    public static String hash(String password) {
        byte[] salt = new byte[SALT_BYTES];
        RANDOM.nextBytes(salt);
        byte[] hash = pbkdf2(password, salt, ITERATIONS);
        Base64.Encoder encoder = Base64.getEncoder();
        return ITERATIONS + ":" + encoder.encodeToString(salt) + ":" + encoder.encodeToString(hash);
    }

    /**
     * Checks a typed password against a stored hash.
     *
     * @param password the plain text password the user typed
     * @param stored   the value produced earlier by hash()
     * @return true when the password matches
     */
    public static boolean matches(String password, String stored) {
        if (password == null || stored == null) {
            return false;
        }
        String[] parts = stored.split(":");
        if (parts.length != 3) {
            return false;
        }
        try {
            int iterations = Integer.parseInt(parts[0]);
            Base64.Decoder decoder = Base64.getDecoder();
            byte[] salt = decoder.decode(parts[1]);
            byte[] expected = decoder.decode(parts[2]);
            byte[] actual = pbkdf2(password, salt, iterations);
            // Constant-time compare, so the time taken does not leak the hash.
            return MessageDigest.isEqual(expected, actual);
        } catch (IllegalArgumentException e) {
            // A malformed stored value can never match.
            return false;
        }
    }

    private static byte[] pbkdf2(String password, byte[] salt, int iterations) {
        try {
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, iterations, KEY_LENGTH);
            SecretKeyFactory factory = SecretKeyFactory.getInstance(ALGORITHM);
            return factory.generateSecret(spec).getEncoded();
        } catch (InvalidKeySpecException | java.security.NoSuchAlgorithmException e) {
            // PBKDF2WithHmacSHA256 is part of every standard JDK, so this cannot happen.
            throw new IllegalStateException("PBKDF2 hashing is not available", e);
        }
    }
}
