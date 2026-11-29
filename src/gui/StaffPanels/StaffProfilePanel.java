package gui.StaffPanels;

import java.awt.GridLayout;
import javax.swing.*;
import models.Staff;
import models.User;
import utils.FileManager;

public class StaffProfilePanel extends JPanel{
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
        this.setLayout(new GridLayout(5,2,10,20));
        this.add(IdLabel);
        this.add(IdField);
        this.add(nameLabel);
        this.add(nameField);
        this.add(userameLabel);
        this.add(usernameField);
        this.add(passwordLabel);
        this.add(passwordField);
        this.add(modifyButton);
        IdField.setText(staff.getStaffId());
        nameField.setText(staff.getStaffName());
        usernameField.setText(staff.getStaffUsername());
        passwordField.setText(staff.getStaffPassword());
        nameField.setEditable(false);
        usernameField.setEditable(false);
        passwordField.setEditable(false);
        modifyButton.addActionListener(e -> profileActions(staff));

    }
    
    private void profileActions(Staff staff){
        FileManager.loadUsers();
        
        String Id = staff.getStaffId();
        JTextField name = new JTextField();
        JTextField username = new JTextField();
        JTextField password = new JTextField();

        JPanel updateProfilePanel = new JPanel(new GridLayout(0, 1, 5, 5));
        updateProfilePanel.add(new JLabel("Enter new name:"));
        updateProfilePanel.add(name);
        name.setText(staff.getStaffName());
        updateProfilePanel.add(new JLabel("Enter new username:"));
        updateProfilePanel.add(username);
        username.setText(staff.getStaffUsername());
        updateProfilePanel.add(new JLabel("Enter new password:"));
        updateProfilePanel.add(password);
        password.setText(staff.getStaffPassword());
        
        int result = JOptionPane.showConfirmDialog(this, updateProfilePanel, 
            "update profile",JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION){
            String newName = name.getText().trim();
            String newUsername = username.getText().trim();
            String newPass = password.getText().trim();
            
            if (newName.isEmpty() || newUsername.isEmpty() || newPass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "fields cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int pos = 0;
            for(User u : FileManager.users){
                if(u.getUserId().equals(Id)){           
                    User user = new Staff(Id, newName, newUsername, newPass);
                    staff = new Staff(Id, newName, newUsername, newPass);
                    FileManager.users.set(pos, user);
                    break;
                }
                pos++;
            }
            
            nameField.setText(newName);
            usernameField.setText(newUsername);
            passwordField.setText(newPass);
        }
        
        FileManager.saveUsers();
    }
}
