// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.repository;

import com.mpoly.wiki.model.Admin;
import com.mpoly.wiki.util.PasswordHasher;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Admin accounts kept in memory (a HashMap keyed by username).
 *
 * Passwords are hashed here at start-up, never stored as plain text:
 *   huangchenhang / 123  - the admin from Part A
 *   1 / 1                - the test account the Part B brief asks for
 */
@Repository
public class InMemoryAdminRepository implements AdminRepository {

    private final Map<String, Admin> adminsByUsername = new ConcurrentHashMap<>();

    public InMemoryAdminRepository() {
        save(new Admin("huangchenhang", PasswordHasher.hash("123"), "Huang Chenhang"));
        save(new Admin("1", PasswordHasher.hash("1"), "Test Admin"));
    }

    @Override
    public Optional<Admin> findByUsername(String username) {
        if (username == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(adminsByUsername.get(username));
    }

    @Override
    public boolean existsByUsername(String username) {
        return username != null && adminsByUsername.containsKey(username);
    }

    @Override
    public Admin save(Admin admin) {
        adminsByUsername.put(admin.getUsername(), admin);
        return admin;
    }
}
