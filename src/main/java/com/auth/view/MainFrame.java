package com.auth.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import com.auth.controller.AuthController;
import com.auth.utils.LoggerUtil;

public class MainFrame extends JFrame {
    private AuthController controller;
    private JLabel welcomeLabel;
    private JButton logoutButton;

    public MainFrame(AuthController controller) {
        this.controller = controller;
        setupUI();
        LoggerUtil.logAction("UI_EVENT", "MainFrame abierto para usuario: " + controller.getCurrentUser().getUsername());
    }

    private void setupUI() {
        setTitle("Panel Principal - Sistema de Autenticación");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        centerPanel.setBackground(new Color(240, 240, 240));

        welcomeLabel = new JLabel();
        welcomeLabel.setText("¡Bienvenido, " + controller.getCurrentUser().getUsername() + "!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        centerPanel.add(welcomeLabel);

        JLabel emailLabel = new JLabel();
        emailLabel.setText("Email: " + controller.getCurrentUser().getEmail());
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        emailLabel.setHorizontalAlignment(SwingConstants.CENTER);
        centerPanel.add(emailLabel);

        JLabel createdLabel = new JLabel();
        createdLabel.setText("Creado: " + controller.getCurrentUser().getCreatedAt());
        createdLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        createdLabel.setHorizontalAlignment(SwingConstants.CENTER);
        centerPanel.add(createdLabel);

        logoutButton = new JButton("Cerrar Sesión");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 14));
        logoutButton.addActionListener(this::handleLogout);

        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(logoutButton, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    private void handleLogout(ActionEvent e) {
        controller.handleLogout();
        JOptionPane.showMessageDialog(this, "Has cerrado sesión correctamente", "Logout", JOptionPane.INFORMATION_MESSAGE);
        dispose();
        new LoginFrame();
        LoggerUtil.logAction("UI_EVENT", "MainFrame cerrado - Usuario deslogueado");
    }
}
