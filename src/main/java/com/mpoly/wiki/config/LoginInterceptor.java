// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.config;

import com.mpoly.wiki.util.SessionKeys;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Guards every page under /admin. If the session has no loggedInAdmin the
 * visitor is redirected to the login page before the controller runs.
 */
@Component
public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        // Do not create a new session just to look for the login state.
        HttpSession session = request.getSession(false);

        if (session != null && session.getAttribute(SessionKeys.LOGGED_IN_ADMIN) != null) {
            // Signed in: let the request continue to the controller.
            return true;
        }

        // Not signed in: send the guest to the login page with a short message.
        response.sendRedirect(request.getContextPath() + "/login?required");
        return false;
    }
}
