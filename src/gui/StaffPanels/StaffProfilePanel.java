package gui.StaffPanels;

import java.awt.GridLayout;
import javax.swing.*;
import models.Staff;
import models.User;
import utils.FileManager;

public class StaffProfilePanel extends JPanel {
    JLabel nameLabel = new JLabel("Name: ");
    JTextField nameField = new JTextField("");
    JLabel userameLabel = new JLabel("Username: ");
    JTextField usernameField = new JTextField("");     
    JLabel IdLabel = new JLabel("ID: ");
    JLabel IdField = new JLabel("");
    JLabel passwordLabel = new JLabel("Password:");
    JTextField passwordField = new JPasswordField("");
    JButton modifyButton = new JButton("Modify");

    public StaffProfilePanel(Staff staff) {
        this.setLayout(new GridLayout(5, 2, 10, 20));
        this.add(IdLabel);
        this.add(IdField);
        this.add(nameLabel);
        this.add(nameField);
        this.add(userameLabel);
        this.add(usernameField);
        this.add(passwordLabel);
        this.add(passwordField);
        this.add(modifyButton);

        IdField.setText(staff.getUserId());
        nameField.setText(staff.getUserName());
        usernameField.setText(staff.getUserUsername());
        passwordField.setText(staff.getUserPassword());

        nameField.setEditable(false);
        usernameField.setEditable(false);
        passwordField.setEditable(false);

        modifyButton.addActionListener(e -> profileActions(staff));
    }

    private void profileActions(Staff staff) {
        FileManager.loadUsers();

        String Id = staff.getUserId();
        JTextField name = new JTextField(staff.getUserName());
        JTextField username = new JTextField(staff.getUserUsername());
        JTextField password = new JTextField(staff.getUserPassword());

        JPanel updateProfilePanel = new JPanel(new GridLayout(0, 1, 5, 5));
        updateProfilePanel.add(new JLabel("Enter new name:"));
        updateProfilePanel.add(name);
        updateProfilePanel.add(new JLabel("Enter new username:"));
        updateProfilePanel.add(username);
        updateProfilePanel.add(new JLabel("Enter new password:"));
        updateProfilePanel.add(password);

        int result = JOptionPane.showConfirmDialog(this, updateProfilePanel,
                "Update Profile", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            String newName = name.getText().trim();
            String newUsername = username.getText().trim();
            String newPass = password.getText().trim();

            if (newName.isEmpty() || newUsername.isEmpty() || newPass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fields cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            staff.setUserName(newName);
            staff.setUserUsername(newUsername);
            staff.setUserPassword(newPass);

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
}