// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.config;

import com.mpoly.wiki.model.Admin;
import com.mpoly.wiki.util.SessionKeys;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * Adds the signed-in admin (or null for a guest) to every page model, so the
 * shared header fragment can show the Login link or the Logout button without
 * every controller having to do it.
 */
@ControllerAdvice
public class GlobalModelAttributes {

    @ModelAttribute("currentAdmin")
    public Admin currentAdmin(HttpSession session) {
        Object stored = session.getAttribute(SessionKeys.LOGGED_IN_ADMIN);
        return (stored instanceof Admin) ? (Admin) stored : null;
    }
}
