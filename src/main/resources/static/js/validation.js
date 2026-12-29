/*
   Huang Chenhang - s1580550
   BIT235 Assessment 2, Part B - Wiki Application

   JavaScript validation for the forms, plus the "are you sure?" question
   before something is saved or deleted.

   The HTML attributes (required, minlength, maxlength, pattern) are the first
   check. This file adds a second, friendlier check and stops the form from
   being sent when a value is wrong - so the server is not called for nothing.
*/
(function () {
    "use strict";

    function trim(text) {
        return text.replace(/^\s+|\s+$/g, "");
    }

    function byId(id) {
        return document.getElementById(id);
    }

    function showError(message) {
        var box = byId("formError");
        if (box) {
            box.textContent = message;
            box.className = "form-error visible";
        }
    }

    function clearError() {
        var box = byId("formError");
        if (box) {
            box.textContent = "";
            box.className = "form-error";
        }
    }

    // ---- the validators: return true when the form may be sent ------------

    function validateLogin() {
        var username = trim(byId("username").value);
        var password = byId("password").value;
        if (username === "" || password === "") {
            showError("Please enter both a username and a password.");
            return false;
        }
        return true;
    }

    function validateRegister() {
        var username = trim(byId("username").value);
        var password = byId("password").value;
        var confirm = byId("confirmPassword").value;

        if (!/^[A-Za-z0-9_]{3,20}$/.test(username)) {
            showError("The username must be 3 to 20 characters: letters, digits or underscore only.");
            return false;
        }
        if (password.length < 4) {
            showError("The password must be at least 4 characters long.");
            return false;
        }
        if (password !== confirm) {
            showError("The two passwords do not match.");
            return false;
        }
        return true;
    }

    function validateArticle() {
        var title = trim(byId("title").value);
        var category = byId("categoryId").value;
        var body = trim(byId("body").value);

        if (title === "") {
            showError("Please enter a title for the article.");
            return false;
        }
        if (title.length > 120) {
            showError("The title must be 120 characters or fewer.");
            return false;
        }
        if (category === "") {
            showError("Please choose a category for the article.");
            return false;
        }
        if (body.length < 20) {
            showError("The article text must be at least 20 characters long.");
            return false;
        }
        return true;
    }

    function validateCategory() {
        var name = trim(byId("name").value);
        if (name === "") {
            showError("Please enter a category name.");
            return false;
        }
        if (name.length < 2) {
            showError("The category name must be at least 2 characters long.");
            return false;
        }
        if (name.length > 40) {
            showError("The category name must be 40 characters or fewer.");
            return false;
        }
        return true;
    }

    // ---- attach the validators and the confirm question to each form -------

    function attach(formId, validator) {
        var form = byId(formId);
        if (!form) {
            return;
        }
        form.addEventListener("submit", function (event) {
            clearError();
            if (validator && !validator()) {
                event.preventDefault();       // do not send a wrong form
                return;
            }
            var question = form.getAttribute("data-confirm");
            if (question && !window.confirm(question)) {
                event.preventDefault();       // the admin pressed Cancel
            }
        });
    }

    document.addEventListener("DOMContentLoaded", function () {
        attach("loginForm", validateLogin);
        attach("registerForm", validateRegister);
        attach("articleForm", validateArticle);
        attach("categoryForm", validateCategory);
    });
}());
