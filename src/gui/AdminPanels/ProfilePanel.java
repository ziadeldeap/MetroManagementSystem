package gui.AdminPanels;

import java.awt.GridLayout;
import javax.swing.*;
import models.User;
import utils.FileManager;

public class ProfilePanel extends JPanel {
    private final JLabel idField = new JLabel();
    private final JTextField nameField = new JTextField();
    private final JTextField usernameField = new JTextField();
    private final JTextField passwordField = new JPasswordField();
    private final JButton modifyButton = new JButton("Modify");

    public ProfilePanel(User user) {
        setLayout(new GridLayout(5, 2, 10, 20));
        add(new JLabel("ID: "));
        add(idField);
        add(new JLabel("Name: "));
        add(nameField);
        add(new JLabel("Username: "));
        add(usernameField);
        add(new JLabel("Password:"));
        add(passwordField);
        add(modifyButton);

        idField.setText(user.getUserId());
        nameField.setText(user.getUserName());
        usernameField.setText(user.getUserUsername());
        passwordField.setText(user.getUserPassword());

        nameField.setEditable(false);
        usernameField.setEditable(false);
        passwordField.setEditable(false);

        modifyButton.addActionListener(e -> profileActions(user));
    }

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
