package gui;

import gui.AdminPanels.*;
import javax.swing.*;
import java.awt.*;
import models.Admin;


public class AdminDashboard{
    
    
    JFrame frame = new JFrame("Admin Dashboard");
    JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.LEFT);
    
    JPanel head = new JPanel();
    
    //head panel
    JLabel pageTitle = new JLabel("Admin");
    JButton logoutButton = new JButton("Logout");

    AdminDashboard(Admin admin){
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420,420);
        frame.setLayout(new BorderLayout());
        frame.setVisible(true);
        frame.add(head,BorderLayout.NORTH);
        frame.add(tabbedPane,BorderLayout.CENTER);
        
        head.setLayout(new BorderLayout());
        head.add(pageTitle,BorderLayout.CENTER);
        head.add(logoutButton,BorderLayout.EAST);
        logoutButton.addActionListener(e -> logoutAction());
        
        StationsPanel stations = new StationsPanel();
        ProfilePanel profile = new ProfilePanel(admin);
        TrainsPanel trains = new TrainsPanel();
        MetroLinesPanel lines = new MetroLinesPanel();
        ReportsPanel reports = new ReportsPanel();
        
        tabbedPane.addTab("profile", profile);
        tabbedPane.addTab("stations", stations);
        tabbedPane.addTab("lines", lines);
        tabbedPane.addTab("trains", trains);
        tabbedPane.addTab("reports", reports);

    } 
    
    private void logoutAction(){
        LoginFrame login = new LoginFrame();
        frame.setVisible(false);
    }
}