package gui;

import gui.StaffPanels.*;
import javax.swing.*;
import java.awt.*;
import models.Staff;

public class StaffDashboard {

    JFrame frame = new JFrame();
    JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.LEFT);

    JPanel head = new JPanel();
    
    JLabel frameTitle = new JLabel("Staff");
    JButton logoutButton = new JButton("Logout");
    
    StaffDashboard(Staff staff){
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420,420);
        frame.setLayout(new BorderLayout());
        frame.setVisible(true);
        
        frame.add(head,BorderLayout.NORTH);
        head.add(frameTitle);
        head.add(logoutButton);
        logoutButton.setFocusable(false);
        logoutButton.addActionListener(e -> logoutAction());

        StaffProfilePanel profile = new StaffProfilePanel(staff);
        TicketPanel tickets = new TicketPanel();
        SchedulePanel schedule = new SchedulePanel();
        
        frame.add(tabbedPane, BorderLayout.CENTER);        
        tabbedPane.addTab("profile", profile);
        tabbedPane.addTab("Tickets", tickets);
        tabbedPane.addTab("Schedules", schedule);
        
    }
    
    private void logoutAction(){
        LoginFrame login = new LoginFrame();
        frame.setVisible(false);
    }
}
