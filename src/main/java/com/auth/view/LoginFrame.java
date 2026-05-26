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
import javax.swing.SwingUtilities;

import com.auth.controller.AuthController;
import com.auth.utils.LoggerUtil;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton registerButton;
    private AuthController controller;

    public LoginFrame() {
        controller = new AuthController();
        setupUI();
        LoggerUtil.logAction("UI_EVENT", "LoginFrame abierto");
    }

    private void setupUI() {
        setTitle("Login - Sistema de Autenticación");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Usuario:"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Contraseña:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        loginButton = new JButton("Iniciar Sesión");
        loginButton.addActionListener(this::handleLogin);
        panel.add(loginButton);

        registerButton = new JButton("Registrarse");
        registerButton.addActionListener(this::handleRegister);
        panel.add(registerButton);

        add(panel);
        setVisible(true);
    }

    private void handleLogin(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor completa todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            LoggerUtil.logWarn("Intento de login con campos vacíos");
            return;
        }

        if (controller.handleLogin(username, password)) {
            JOptionPane.showMessageDialog(this, "¡Bienvenido " + username + "!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            openMainFrame();
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleRegister(ActionEvent e) {
        dispose();
        new RegisterFrame();
        LoggerUtil.logAction("UI_EVENT", "Abierto RegisterFrame desde LoginFrame");
    }

    private void openMainFrame() {
        dispose();
        new MainFrame(controller);
        LoggerUtil.logAction("UI_EVENT", "Abierto MainFrame después de login exitoso");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}
