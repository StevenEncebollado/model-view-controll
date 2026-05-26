package com.auth;

import com.auth.utils.LoggerUtil;
import com.auth.view.LoginFrame;

public class App {
    public static void main(String[] args) {
        LoggerUtil.logInfo("=== APLICACIÓN INICIADA ===");
        LoggerUtil.logInfo("Sistema de Autenticación iniciado");

        try {
            javax.swing.SwingUtilities.invokeLater(() -> {
                new LoginFrame();
                LoggerUtil.logAction("APP_START", "LoginFrame inicializado exitosamente");
            });
        } catch (Exception e) {
            LoggerUtil.logError("Error crítico al iniciar la aplicación", e);
            System.exit(1);
        }
    }
}
