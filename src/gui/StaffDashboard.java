package gui;

import javax.swing.*;
import java.awt.*;
import models.Staff;
import models.User;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import utils.FileManager;

public class StaffDashboard {
    
    private Staff staff;
    private User user;
    
    JFrame frame = new JFrame();
    JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.LEFT);
    
    JPanel profile = new JPanel();
    JPanel tickets = new JPanel();
    JPanel schedule = new JPanel();
    JPanel head = new JPanel();
    
    //head
    JLabel frameTitle = new JLabel("Staff");
    JButton logoutButton = new JButton("Logout");
    
    //Profile panel
    JLabel staffNameLabel = new JLabel("Name: ");
    JTextField staffNameField = new JTextField("");
    JLabel staffUsernameLabel = new JLabel("Username: ");
    JTextField staffUsernameField = new JTextField("");
    JLabel staffPasswordLabel = new JLabel("Password: ");
    JTextField staffPasswordField = new JPasswordField("");
    JLabel staffIdLabel = new JLabel("ID: ");
    JLabel staffIdField = new JLabel("");
    JButton profileModifyButton = new JButton("Modify");
    
    //Ticket panel
    JButton recordTicketButton = new JButton("Record ticket");
    JButton cancelTicketButton = new JButton("Cancel ticket");
    
    //schedule panel
    JButton createScheduleButton = new JButton("Create train schedule");
    JButton updateScheduleButton = new JButton("Update/cancel schedule");
    
    StaffDashboard(Staff staff){
        this.staff = staff;
        this.user = staff;
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420,420);
        frame.setLayout(new BorderLayout());
        frame.setVisible(true);
        
        frame.add(head,BorderLayout.NORTH);
        head.add(frameTitle);
        head.add(logoutButton);
        logoutButton.setFocusable(false);
                

        frame.add(tabbedPane, BorderLayout.CENTER);        
        tabbedPane.addTab("profile", profile);
        tabbedPane.addTab("Tickets", tickets);
        tabbedPane.addTab("Schedules", schedule);
        
        profile.setLayout(new GridLayout(5,2,10,20));
        profile.add(staffIdLabel);
        profile.add(staffIdField);
        profile.add(staffNameLabel);
        profile.add(staffNameField);
        profile.add(staffUsernameLabel);
        profile.add(staffUsernameField);
        profile.add(staffPasswordLabel);
        profile.add(staffPasswordField);
        profile.add(profileModifyButton);
        staffIdField.setText(staff.getStaffId());
        staffNameField.setText(staff.getStaffName());
        staffUsernameField.setText(staff.getStaffUsername());
        staffPasswordField.setText(staff.getStaffPassword());
        staffNameField.setEditable(false);
        staffUsernameField.setEditable(false);
        staffNameField.setEditable(false);
        staffPasswordField.setEditable(false);
        profileModifyButton.addActionListener(profileModifyListener);
        
        tickets.add(recordTicketButton);
        tickets.add(cancelTicketButton);
        
        schedule.add(createScheduleButton);
        schedule.add(updateScheduleButton);
    }
    
    ActionListener profileModifyListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            FileManager.loadUsers();
            
            JTextField staffNameModify = new JTextField();
            JTextField staffUsernameModify = new JTextField();
            JPasswordField staffPasswordModify = new JPasswordField();
            staffNameModify.setText(staff.getStaffName());
            staffUsernameModify.setText(staff.getStaffUsername());
            staffPasswordModify.setText(staff.getStaffPassword());

            JPanel modifyForm = new JPanel(new GridLayout(0, 1, 5, 5));
            modifyForm.add(new JLabel("New Name:"));
            modifyForm.add(staffNameModify);
            modifyForm.add(new JLabel("New Username:"));
            modifyForm.add(staffUsernameModify);
            modifyForm.add(new JLabel("New password:"));
            modifyForm.add(staffPasswordModify);

            int result = JOptionPane.showConfirmDialog(frame, modifyForm, 
                "Modify profile",JOptionPane.OK_CANCEL_OPTION);

            if (result == JOptionPane.OK_OPTION) {
                String newName = staffNameModify.getText().trim();
                String newUsername = staffUsernameModify.getText().trim();
                String newPass = new String(staffPasswordModify.getPassword());

                if (newName.isEmpty() || newUsername.isEmpty() || newPass.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "one or more fields is empty", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                staff.setStaffName(newName);
                staff.setStaffUsername(newUsername);
                staff.setStaffPassword(newPass);
                user.setUserName(newName);
                user.setUserUsername(newUsername);
                user.setUserPassword(newPass);
                
                for(int i = 0; i < FileManager.users.size(); i++){
                    if(FileManager.users.get(i).getUserId().contentEquals(staff.getStaffId())){
                        FileManager.users.set(i,staff);
                        break;
                    }
                }
                
                FileManager.saveUsers();
                
                staffNameField.setText(newName);
                staffUsernameField.setText(newUsername);
                staffPasswordField.setText(newPass);
            }
        }
    };  
    
}
