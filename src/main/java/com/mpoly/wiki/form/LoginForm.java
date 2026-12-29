// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.form;

/**
 * Backing object for the login form. Spring MVC fills it in from the request
 * parameters (username, password) and the login page reads it back.
 */
public class LoginForm {

    private String username;
    private String password;

    public LoginForm() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
