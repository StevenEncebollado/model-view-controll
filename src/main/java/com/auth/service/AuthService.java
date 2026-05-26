package com.auth.service;

import java.sql.SQLException;

import com.auth.dao.UserDAO;
import com.auth.model.User;
import com.auth.utils.LoggerUtil;
import com.auth.utils.PasswordUtils;

public class AuthService {
    private UserDAO userDAO;

    public AuthService() {
        this.userDAO = new UserDAO();
    }

    public boolean register(String username, String email, String password, String confirmPassword) {
        try {
            if (!PasswordUtils.isValidUsername(username)) {
                LoggerUtil.logRegisterFailed(username, "Username inválido");
                return false;
            }

            if (!PasswordUtils.isValidEmail(email)) {
                LoggerUtil.logRegisterFailed(username, "Email inválido");
                return false;
            }

            if (!PasswordUtils.isValidPassword(password)) {
                LoggerUtil.logRegisterFailed(username, "Contraseña muy corta (mínimo 6 caracteres)");
                return false;
            }

            if (!password.equals(confirmPassword)) {
                LoggerUtil.logRegisterFailed(username, "Las contraseñas no coinciden");
                return false;
            }

            if (userDAO.userExists(username, email)) {
                LoggerUtil.logRegisterFailed(username, "Usuario o email ya existe");
                return false;
            }

            String hashedPassword = PasswordUtils.hashPassword(password);
            User newUser = new User(username, email, hashedPassword);
            boolean saved = userDAO.saveUser(newUser);

            if (saved) {
                LoggerUtil.logRegister(username, email);
                userDAO.logAction("REGISTER", username, "Nuevo usuario registrado");
                return true;
            }
        } catch (SQLException e) {
            LoggerUtil.logError("Error al registrar usuario: " + username, e);
        }
        return false;
    }

    public User login(String username, String password) {
        try {
            User user = userDAO.findByUsername(username);
            if (user == null) {
                LoggerUtil.logLoginAttempt(username, false);
                return null;
            }

            if (PasswordUtils.validatePassword(password, user.getPassword())) {
                LoggerUtil.logLoginAttempt(username, true);
                userDAO.logAction("LOGIN", username, "Inicio de sesión exitoso");
                return user;
            } else {
                LoggerUtil.logLoginAttempt(username, false);
                userDAO.logAction("LOGIN_FAILED", username, "Contraseña incorrecta");
            }
        } catch (SQLException e) {
            LoggerUtil.logError("Error al validar credenciales: " + username, e);
        }
        return null;
    }
}
