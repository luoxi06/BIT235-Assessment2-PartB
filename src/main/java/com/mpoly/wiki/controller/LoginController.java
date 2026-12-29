// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.controller;

import com.mpoly.wiki.exception.InvalidCredentialsException;
import com.mpoly.wiki.exception.InvalidInputException;
import com.mpoly.wiki.form.LoginForm;
import com.mpoly.wiki.form.RegisterForm;
import com.mpoly.wiki.model.Admin;
import com.mpoly.wiki.service.AdminService;
import com.mpoly.wiki.util.SessionKeys;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Login, logout and registration. A successful login stores the Admin in the
 * HTTP session; the LoginInterceptor then lets that visitor into /admin.
 */
@Controller
public class LoginController {

    private final AdminService adminService;

    public LoginController(AdminService adminService) {
        this.adminService = adminService;
    }

    /**
     * Shows the login form.
     *
     * @param logout     present after the user pressed Logout
     * @param required   present when a guest was redirected from the admin area
     * @param registered present after a new account was created
     */
    @GetMapping("/login")
    public String showLoginPage(@RequestParam(name = "logout", required = false) String logout,
                                @RequestParam(name = "required", required = false) String required,
                                @RequestParam(name = "registered", required = false) String registered,
                                HttpSession session,
                                Model model) {

        // Coming back to the login page always starts a fresh login.
        session.removeAttribute(SessionKeys.LOGGED_IN_ADMIN);

        model.addAttribute("loginForm", new LoginForm());

        if (logout != null) {
            model.addAttribute("infoMessage", "You have been logged out successfully.");
        } else if (required != null) {
            model.addAttribute("infoMessage", "Please log in to open the admin area.");
        } else if (registered != null) {
            model.addAttribute("infoMessage", "Account created. You can log in now.");
        }

        return "login";
    }

    /**
     * Checks the submitted credentials and opens a session when they are right.
     */
    @PostMapping("/login")
    public String processLogin(@ModelAttribute("loginForm") LoginForm loginForm,
                               HttpServletRequest request,
                               HttpSession session,
                               Model model) {
        try {
            Admin admin = adminService.authenticate(loginForm.getUsername(), loginForm.getPassword());

            // New session id after login (session fixation protection).
            request.changeSessionId();
            session.setAttribute(SessionKeys.LOGGED_IN_ADMIN, admin);

            // The admin console is the first page after a successful login.
            return "redirect:/admin";

        } catch (InvalidCredentialsException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("loginForm", loginForm);
            return "login";
        }
    }

    /**
     * Logout is a POST because it changes the state of the session.
     */
    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?logout";
    }

    /**
     * Shows the form for registering a new administrator account.
     */
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("registerForm", new RegisterForm());
        return "register";
    }

    /**
     * Creates an admin account. The password is hashed by the service.
     */
    @PostMapping("/register")
    public String register(@ModelAttribute("registerForm") RegisterForm form, Model model) {
        try {
            adminService.register(form.getUsername(), form.getPassword(), form.getConfirmPassword());
            return "redirect:/login?registered";
        } catch (InvalidInputException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("registerForm", form);
            return "register";
        }
    }
}
