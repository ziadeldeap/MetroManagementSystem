package gui.AdminPanels;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import models.User;
import utils.FileManager;

public class AdminProfilePanel extends JPanel {
    
    /*-------> Colors <-------*/
    private static final Color HEADER = Color.decode("#702D45");
    private static final Color SECONDARY = Color.decode("#E99542");
    private static final Color BACKGROUND = Color.decode("#F2EEE8");
    private static final Color PANEL = Color.WHITE;
    private static final Color TEXT = Color.decode("#34343B");
    private static final Color SUBTEXT = Color.decode("#777777");
    
    /*-------> Components <-------*/
    private final JTextField idField = new JTextField();
    private final JTextField nameField = new JTextField();
    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private JButton modifyButton = new JButton("Modify");

    public AdminProfilePanel(User user) {
        setLayout(new BorderLayout(0, 20));
        setBackground(BACKGROUND);
        setBorder(new EmptyBorder(20, 25, 20, 25));

        createHeader();
        createMain();

        idField.setText(user.getUserId());
        nameField.setText(user.getUserName());
        usernameField.setText(user.getUserUsername());
        passwordField.setText(user.getUserPassword());

        idField.setEditable(false);
        nameField.setEditable(false);
        usernameField.setEditable(false);
        passwordField.setEditable(false);

        modifyButton.addActionListener(e -> profileActions(user));
    }

    /*-------> header <-------*/
    private void createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("Profile Details");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("View and update your account information");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(230, 220, 220));

        JPanel text = new JPanel();
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.setBackground(HEADER);
        text.add(title);
        text.add(Box.createVerticalStrut(5));
        text.add(subtitle);

        header.add(text, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);
    }
    
    /*-------> The main panel <-------*/
    private void createMain(){
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BACKGROUND);
        main.add(createInfoPanel(), BorderLayout.NORTH);
        add(main, BorderLayout.CENTER);
    }
    
    /*-------> The fields <-------*/
     private JPanel createInfoPanel() {
        JPanel form = new JPanel(new BorderLayout(0, 15));
        form.setBackground(PANEL);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 220, 215)),
                new EmptyBorder(20, 20, 20, 20)
        ));
        
        
        JLabel title = new JLabel("Your info");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT);

        JPanel fields = new JPanel(new GridLayout(2, 2, 15, 12));
        fields.setBackground(PANEL);
        fields.add(createInputGroup("ID", idField));
        fields.add(createInputGroup("Name", nameField));
        fields.add(createInputGroup("Username", usernameField));
        fields.add(createInputGroup("Password", passwordField));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.setBackground(PANEL);
        modifyButton = createButton("Modify", SECONDARY);
        buttons.add(modifyButton);

        JPanel center = new JPanel(new BorderLayout(0, 15));
        center.setBackground(PANEL);
        center.add(fields, BorderLayout.CENTER);
        center.add(buttons, BorderLayout.SOUTH);

        form.add(title, BorderLayout.NORTH);
        form.add(center, BorderLayout.CENTER);
        return form;
    }
    
     /*-------> Label + field <-------*/
    private JPanel createInputGroup(String text, JTextField field) {
        JPanel panel = new JPanel(new BorderLayout(0, 7));
        panel.setBackground(PANEL);

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(SUBTEXT);

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(150, 35));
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
    
    /*-------> Button design <-------*/
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(125, 38));
        return button;
    }
    

    /*-------> Profile action listener <-------*/
    private void profileActions(User user) {
        FileManager.loadUsers();

        String Id = user.getUserId();
        JTextField name = new JTextField(user.getUserName());
        JTextField username = new JTextField(user.getUserUsername());
        JTextField password = new JTextField(user.getUserPassword());

        JPanel form = new JPanel(new GridLayout(0, 1, 5, 5));
        form.add(new JLabel("Enter new name:"));
        form.add(name);
        form.add(new JLabel("Enter new username:"));
        form.add(username);
        form.add(new JLabel("Enter new password:"));
        form.add(password);

        int result = JOptionPane.showConfirmDialog(this, form, "Update Profile", JOptionPane.OK_CANCEL_OPTION);
        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String newName = name.getText().trim();
        String newUsername = username.getText().trim();
        String newPass = password.getText().trim();

        if (newName.isEmpty() || newUsername.isEmpty() || newPass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fields cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        user.setUserName(newName);
        user.setUserUsername(newUsername);
        user.setUserPassword(newPass);

        for (User u : FileManager.users) {
            if (u.getUserId().equals(Id)) {
                u.setUserName(newName);
                u.setUserUsername(newUsername);
                u.setUserPassword(newPass);
                break;
            }
        }

        nameField.setText(newName);
        usernameField.setText(newUsername);
        passwordField.setText(newPass);

        FileManager.saveUsers();
    }
}

