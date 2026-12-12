package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import models.Admin;
import models.Staff;
import models.User;
import utils.FileManager;

public class LoginFrame extends JFrame {

    private static final Color HEADER = Color.decode("#702D45");
    private static final Color SIDEBAR = Color.decode("#243D63");
    private static final Color PRIMARY = Color.decode("#243D63");
    private static final Color SECONDARY = Color.decode("#E99542");
    private static final Color BACKGROUND = Color.decode("#F2EEE8");
    private static final Color PANEL = Color.WHITE;
    private static final Color TEXT = Color.decode("#34343B");
    private static final Color SUBTEXT = Color.decode("#777777");

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox showPasswordBox;
    private JButton loginButton, exitButton;

    public LoginFrame() {
        setTitle("Metro Management System - Login");
        setSize(460, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout(0, 20));
        root.setBackground(BACKGROUND);
        root.setBorder(new EmptyBorder(20, 25, 25, 25));

        root.add(createHeader(), BorderLayout.NORTH);
        root.add(createLoginCard(), BorderLayout.CENTER);

        setContentPane(root);

        loginButton.addActionListener(e -> handleLogin());
        exitButton.addActionListener(e -> System.exit(0));
        showPasswordBox.addActionListener(e -> togglePassword());

        getRootPane().setDefaultButton(loginButton);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("Metro Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Sign in to access your dashboard");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(230, 220, 220));

        JPanel text = new JPanel();
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.setBackground(HEADER);
        text.add(title);
        text.add(Box.createVerticalStrut(5));
        text.add(subtitle);

        header.add(text, BorderLayout.WEST);
        return header;
    }

    private JPanel createLoginCard() {
        JPanel card = createCard(new BorderLayout(0, 18));

        JLabel title = new JLabel("Account Login");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT);

        JPanel fields = new JPanel();
        fields.setLayout(new BoxLayout(fields, BoxLayout.Y_AXIS));
        fields.setBackground(PANEL);

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        showPasswordBox = new JCheckBox("Show Password");
        showPasswordBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        showPasswordBox.setForeground(SUBTEXT);
        showPasswordBox.setBackground(PANEL);
        showPasswordBox.setFocusPainted(false);
        showPasswordBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel userGroup = createInputGroup("Username", usernameField);
        userGroup.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel passGroup = createInputGroup("Password", passwordField);
        passGroup.setAlignmentX(Component.LEFT_ALIGNMENT);

        fields.add(userGroup);
        fields.add(Box.createVerticalStrut(15));
        fields.add(passGroup);
        fields.add(Box.createVerticalStrut(10));
        fields.add(showPasswordBox);

        JPanel buttons = new JPanel(new GridLayout(1, 2, 12, 0));
        buttons.setBackground(PANEL);

        loginButton = createButton("Login", PRIMARY);
        exitButton = createButton("Exit", HEADER);

        buttons.add(loginButton);
        buttons.add(exitButton);

        card.add(title, BorderLayout.NORTH);
        card.add(fields, BorderLayout.CENTER);
        card.add(buttons, BorderLayout.SOUTH);

        return card;
    }

    private JPanel createInputGroup(String text, JTextField field) {
        JPanel panel = new JPanel(new BorderLayout(0, 7));
        panel.setBackground(PANEL);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(SUBTEXT);

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(150, 38));
        field.setBackground(BACKGROUND);
        field.setForeground(TEXT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215, 210, 205)),
                new EmptyBorder(5, 10, 5, 10)
        ));

        panel.add(label, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);

        return panel;
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(125, 40));

        return button;
    }

    private JPanel createCard(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setBackground(PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 220, 215)),
                new EmptyBorder(20, 20, 20, 20)
        ));
        return panel;
    }

    private void togglePassword() {
        if (showPasswordBox.isSelected()) {
            passwordField.setEchoChar((char) 0);
        } else {
            passwordField.setEchoChar('•');
        }
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter both username and password!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        FileManager.loadUsers();
        User user = FileManager.authenticate(username, password);

        if (user == null) {
            JOptionPane.showMessageDialog(this,
                    "Invalid username or password!",
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
            return;
        }

        if (user instanceof Admin) {
            new AdminDashboard((Admin) user);
            dispose();
        } else if (user instanceof Staff) {
            new StaffDashboard((Staff) user);
            dispose();
        }
    }
}