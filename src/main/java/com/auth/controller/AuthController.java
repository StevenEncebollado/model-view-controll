package com.auth.controller;

import com.auth.model.User;
import com.auth.service.AuthService;
import com.auth.utils.LoggerUtil;

public class AuthController {
    private AuthService authService;
    private User currentUser;

    public AuthController() {
        this.authService = new AuthService();
    }

    public boolean handleRegister(String username, String email, String password, String confirmPassword) {
        LoggerUtil.logInfo("Intento de registro: " + username);
        return authService.register(username, email, password, confirmPassword);
    }

    public boolean handleLogin(String username, String password) {
        LoggerUtil.logInfo("Intento de login: " + username);
        User user = authService.login(username, password);
        if (user != null) {
            this.currentUser = user;
            return true;
        }
        return false;
    }

    public void handleLogout() {
        if (currentUser != null) {
            LoggerUtil.logAction("LOGOUT", currentUser.getUsername());
            this.currentUser = null;
        }
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }
}
