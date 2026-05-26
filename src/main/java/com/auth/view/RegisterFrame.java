package com.auth.view;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import com.auth.controller.AuthController;
import com.auth.utils.LoggerUtil;
import com.auth.utils.PasswordUtils;

public class RegisterFrame extends JFrame {
    private JTextField usernameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JButton registerButton;
    private JButton backButton;
    private AuthController controller;

    public RegisterFrame() {
        controller = new AuthController();
        setupUI();
        LoggerUtil.logAction("UI_EVENT", "RegisterFrame abierto");
    }

    private void setupUI() {
        setTitle("Registro - Sistema de Autenticación");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 350);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Usuario:"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Email:"));
        emailField = new JTextField();
        panel.add(emailField);

        panel.add(new JLabel("Contraseña:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        panel.add(new JLabel("Confirmar Contraseña:"));
        confirmPasswordField = new JPasswordField();
        panel.add(confirmPasswordField);

        registerButton = new JButton("Registrarse");
        registerButton.addActionListener(this::handleRegister);
        panel.add(registerButton);

        backButton = new JButton("Volver al Login");
        backButton.addActionListener(this::handleBack);
        panel.add(backButton);

        add(panel);
        setVisible(true);
    }

    private void handleRegister(ActionEvent e) {
        String username = usernameField.getText();
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor completa todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            LoggerUtil.logWarn("Intento de registro con campos vacíos");
            return;
        }

        if (!PasswordUtils.isValidUsername(username)) {
            JOptionPane.showMessageDialog(this, "Usuario inválido (3-50 caracteres, solo alfanuméricos y _)", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!PasswordUtils.isValidEmail(email)) {
            JOptionPane.showMessageDialog(this, "Email inválido", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!PasswordUtils.isValidPassword(password)) {
            JOptionPane.showMessageDialog(this, "Contraseña debe tener al menos 6 caracteres", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (controller.handleRegister(username, email, password, confirmPassword)) {
            JOptionPane.showMessageDialog(this, "¡Registro exitoso! Ahora puedes iniciar sesión", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            handleBack(e);
        } else {
            JOptionPane.showMessageDialog(this, "Error en el registro. Verifique que el usuario/email no exista", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleBack(ActionEvent e) {
        dispose();
        new LoginFrame();
        LoggerUtil.logAction("UI_EVENT", "Vuelto a LoginFrame desde RegisterFrame");
    }
}
