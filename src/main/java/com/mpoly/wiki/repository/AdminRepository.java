// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.repository;

import com.mpoly.wiki.model.Admin;

import java.util.Optional;

/**
 * Data access for administrator accounts. The service only knows this
 * interface, so the storage can change without changing the login logic.
 */
public interface AdminRepository {

    Optional<Admin> findByUsername(String username);

    boolean existsByUsername(String username);

    Admin save(Admin admin);
}
