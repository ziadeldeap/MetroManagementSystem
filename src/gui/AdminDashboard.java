package gui;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.*;
import java.awt.*;
import models.Admin;
import models.Station;
import models.User;
import utils.FileManager;

public class AdminDashboard{
    Admin admin;
    User user;
    
    JFrame frame = new JFrame("Admin Dashboard");
    JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.LEFT);
    
    JPanel profile = new JPanel();
    JPanel lines = new JPanel();
    JPanel trains = new JPanel();
    JPanel reports = new JPanel();
    JPanel stations = new JPanel();
    JPanel head = new JPanel();
    
    //headpanel
    JLabel pageTitle = new JLabel("Admin");
    JButton logoutButton = new JButton("Logout");

    //Profile panel
    JLabel adminNameLabel = new JLabel("Name: ");
    JTextField adminNameField = new JTextField("");
    JLabel adminUserameLabel = new JLabel("Username: ");
    JTextField adminUsernameField = new JTextField("");     
    JLabel adminIdLabel = new JLabel("ID: ");
    JLabel adminIdField = new JLabel("");
    JLabel adminPasswordLabel = new JLabel("Password:");
    JTextField adminPasswordField = new JPasswordField("");
    JButton profileModifyButton = new JButton("Modify");
    
    //Station panel
    JButton createStationButton = new JButton("Add station");
    JButton updateStationButton = new JButton("Update station");
    JButton deleteStationButton = new JButton("Delete station");
    JButton listAllStationsButton = new JButton("List station");
    JButton searchStationButton = new JButton("Search station");
    
    //Lines panel
    JButton createLineButton = new JButton("Add station");
    JButton addStationButton = new JButton("Update station");
    
    //Trains panel
    JButton recordTrainsButton = new JButton("Record a train");
    JButton updateTrainsButton = new JButton("Update a train");
    JButton listTrainsButton = new JButton("List trains");
    
    //Reports panel
    JButton tripReportsButton = new JButton("Trip report");
    JButton ticketReportsButton = new JButton("Tickets report");
    JButton revenueReportsButton = new JButton("Revenue report");

    AdminDashboard(Admin admin){
        this.admin = admin;
        this.user = admin;
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420,420);
        frame.setLayout(new BorderLayout());
        frame.setVisible(true);
        frame.add(head,BorderLayout.NORTH);
        frame.add(tabbedPane,BorderLayout.CENTER);
        
        head.setLayout(new BorderLayout());
        head.add(pageTitle,BorderLayout.CENTER);
        head.add(logoutButton,BorderLayout.EAST);
        
        tabbedPane.addTab("profile", profile);
        tabbedPane.addTab("stations", stations);
        tabbedPane.addTab("lines", lines);
        tabbedPane.addTab("trains", trains);
        tabbedPane.addTab("reports", reports);

        profile.setLayout(new GridLayout(5,2,10,20));
        profile.add(adminIdLabel);
        profile.add(adminIdField);
        profile.add(adminNameLabel);
        profile.add(adminNameField);
        profile.add(adminUserameLabel);
        profile.add(adminUsernameField);
        profile.add(adminPasswordLabel);
        profile.add(adminPasswordField);
        profile.add(profileModifyButton);
        adminIdField.setText(admin.getAdminId());
        adminNameField.setText(admin.getAdminName());
        adminUsernameField.setText(admin.getAdminUsername());
        adminPasswordField.setText(admin.getAdminPassword());
        adminNameField.setEditable(false);
        adminUsernameField.setEditable(false);
        adminNameField.setEditable(false);
        adminPasswordField.setEditable(false);
        profileModifyButton.addActionListener(profileModifyListener);
        
        stations.add(createStationButton);
        stations.add(updateStationButton);
        stations.add(deleteStationButton);
        stations.add(listAllStationsButton);
        stations.add(searchStationButton);
        createStationButton.addActionListener(addStation);
        updateStationButton.addActionListener(modifyStation);
        deleteStationButton.addActionListener(deleteStation);
        listAllStationsButton.addActionListener(listStations);
        searchStationButton.addActionListener(searchForStation);
        
        lines.add(createLineButton);
        lines.add(addStationButton);
        
        
        trains.add(recordTrainsButton);
        trains.add(updateTrainsButton);
        trains.add(listTrainsButton);
        
        
        reports.add(tripReportsButton);
        reports.add(ticketReportsButton);
        reports.add(revenueReportsButton);
    }   
    ActionListener profileModifyListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            FileManager.loadUsers();
            
            JTextField adminNameModify = new JTextField();
            JTextField adminUsernameModify = new JTextField();
            JPasswordField adminPasswordModify = new JPasswordField();
            adminNameModify.setText(admin.getAdminName());
            adminUsernameModify.setText(admin.getAdminUsername());
            adminPasswordModify.setText(admin.getAdminPassword());

            JPanel modifyForm = new JPanel(new GridLayout(0, 1, 5, 5));
            modifyForm.add(new JLabel("New Name:"));
            modifyForm.add(adminNameModify);
            modifyForm.add(new JLabel("New Username:"));
            modifyForm.add(adminUsernameModify);
            modifyForm.add(new JLabel("New password:"));
            modifyForm.add(adminPasswordModify);

            int result = JOptionPane.showConfirmDialog(frame, modifyForm, 
                "Modify profile",JOptionPane.OK_CANCEL_OPTION);

            if (result == JOptionPane.OK_OPTION) {
                String newName = adminNameModify.getText().trim();
                String newUsername = adminUsernameModify.getText().trim();
                String newPass = new String(adminPasswordModify.getPassword());

                if (newName.isEmpty() || newUsername.isEmpty() || newPass.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "one or more fields is empty", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                admin.setAdminName(newName);
                admin.setAdminUsername(newUsername);
                admin.setAdminPassword(newPass);
                user.setUserName(newName);
                user.setUserUsername(newUsername);
                user.setUserPassword(newPass);
                
                for(int i = 0; i < FileManager.users.size(); i++){
                    if(FileManager.users.get(i).getUserId().contentEquals(admin.getAdminId())){
                        FileManager.users.set(i,admin);
                        break;
                    }
                }
                
                FileManager.saveUsers();
                
                adminNameField.setText(newName);
                adminUsernameField.setText(newUsername);
                adminPasswordField.setText(newPass);
            }
        }
    };     
    
    ActionListener addStation = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            FileManager.loadStations();
            
            JTextField stationId = new JTextField();
            JTextField stationName = new JTextField();
            JTextField stationLocation = new JTextField();
            
            JPanel addTrainPanel = new JPanel(new GridLayout(0, 1, 5, 5));
            addTrainPanel.add(new JLabel("new station's Id:"));
            addTrainPanel.add(stationId);
            addTrainPanel.add(new JLabel("new station's name:"));
            addTrainPanel.add(stationName);
            addTrainPanel.add(new JLabel("new station's location:"));
            addTrainPanel.add(stationLocation);
            
            int result = JOptionPane.showConfirmDialog(frame, addTrainPanel, 
                "add station",JOptionPane.OK_CANCEL_OPTION);
            
            if (result == JOptionPane.OK_OPTION) {
                String newId = stationId.getText().trim();
                String newName = stationName.getText().trim();
                String newLocation = stationLocation.getText().trim();

                if (newName.isEmpty() || newId.isEmpty() || newLocation.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "one or more fields is empty", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                Station station = new Station(newId, newName, newLocation);
                FileManager.stations.add(station);
                
                FileManager.saveStations();
            }
        }
    };
    
    ActionListener modifyStation = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            FileManager.loadStations();
            
            JTextField stationId = new JTextField();
            JTextField stationName = new JTextField();
            JTextField stationLocation = new JTextField();
            
            JPanel addTrainPanel = new JPanel(new GridLayout(0, 1, 5, 5));
            addTrainPanel.add(new JLabel("The ID of the station you want to update:"));
            addTrainPanel.add(stationId);
            addTrainPanel.add(new JLabel("Enter new name:"));
            addTrainPanel.add(stationName);
            addTrainPanel.add(new JLabel("Enter new location:"));
            addTrainPanel.add(stationLocation);
            
            int result = JOptionPane.showConfirmDialog(frame, addTrainPanel, 
                "add station",JOptionPane.OK_CANCEL_OPTION);
            
            if (result == JOptionPane.OK_OPTION) {
                String currentId = stationId.getText().trim();
                String newName = stationName.getText().trim();
                String newLocation = stationLocation.getText().trim();

                if (newName.isEmpty() || currentId.isEmpty() || newLocation.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "one or more fields is empty", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                Station station = new Station(currentId, newName, newLocation);
                for(int i = 0; i < FileManager.stations.size(); i++){
                    if(FileManager.stations.get(i).getStationId().contentEquals(currentId)){
                        FileManager.stations.set(i,station);
                        break;
                    }
                } 
                
                FileManager.saveStations();
            }
        }
    };
    
    ActionListener deleteStation = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            FileManager.loadStations();
            
            JTextField stationId = new JTextField();
            
            JPanel deleteTrainPanel = new JPanel(new GridLayout(0, 1, 5, 5));
            deleteTrainPanel.add(new JLabel("Enter station's Id:"));
            deleteTrainPanel.add(stationId);
            
            int result = JOptionPane.showConfirmDialog(frame, deleteTrainPanel, 
                "remove station",JOptionPane.OK_CANCEL_OPTION);
            
            if (result == JOptionPane.OK_OPTION) {
                String currentId = stationId.getText().trim();

                if (currentId.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "an id must be entered", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                for(int i = 0; i < FileManager.users.size(); i++){
                    if(FileManager.stations.get(i).getStationId().contentEquals(currentId)){
                        FileManager.stations.remove(i);
                        break;
                    }
                } 
                
                FileManager.saveStations();
            }
        }
    };
    
    ActionListener listStations = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            FileManager.loadStations();
                        
            JPanel listStationsPanel = new JPanel(new GridLayout(0, 1, 5, 5));
            listStationsPanel.add(new JLabel("Id  ,  Station name   ,   Location"));
            
            for (Station u : FileManager.stations){
                listStationsPanel.add(new JLabel(u.toFileString()));
            }
            
            JOptionPane.showMessageDialog(frame, listStationsPanel, "list station",JOptionPane.PLAIN_MESSAGE);
    
            FileManager.saveStations();
        }
    };
    
    ActionListener searchForStation = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            FileManager.loadStations();
            
            JTextField stationId = new JTextField();
            
            JPanel searchStationPanel = new JPanel(new GridLayout(0, 1, 5, 5));
            searchStationPanel.add(new JLabel("Enter station's Id:"));
            searchStationPanel.add(stationId);
            
            int result = JOptionPane.showConfirmDialog(frame, searchStationPanel, 
                "search for station",JOptionPane.OK_CANCEL_OPTION);
            
            if(result == JOptionPane.OK_OPTION){
                String enteredId = stationId.getText().trim();
                if (enteredId.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "an Id must be entered", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                for (Station u : FileManager.stations){
                    if(u.getStationId().equals(enteredId)){
                        JPanel searchResultPanel = new JPanel(new GridLayout(0, 1, 5, 5));
                        searchResultPanel.add(new JLabel("your search result"));
                        searchResultPanel.add(new JLabel(u.toFileString()));
                        JOptionPane.showMessageDialog(frame, searchResultPanel, "The result", JOptionPane.PLAIN_MESSAGE);
                        break;
                    }
                }
            }
            
            FileManager.saveStations();               
        }
    };
}
