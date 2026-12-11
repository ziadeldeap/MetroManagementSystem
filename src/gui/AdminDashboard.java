package gui;

import gui.AdminPanels.*;
import javax.swing.*;
import java.awt.*;
import models.Admin;

public class AdminDashboard {
    JFrame frame = new JFrame("Admin Dashboard");
    JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.LEFT);
    JPanel head = new JPanel();
    JLabel pageTitle = new JLabel("Admin");
    JButton logoutButton = new JButton("Logout");

    AdminDashboard(Admin admin) {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 420);
        frame.setLayout(new BorderLayout());
        frame.add(head, BorderLayout.NORTH);
        frame.add(tabbedPane, BorderLayout.CENTER);

        head.setLayout(new BorderLayout());
        head.add(pageTitle, BorderLayout.CENTER);
        head.add(logoutButton, BorderLayout.EAST);
        logoutButton.addActionListener(e -> logoutAction());

        tabbedPane.addTab("profile", new ProfilePanel(admin));
        tabbedPane.addTab("stations", new StationsPanel());
        tabbedPane.addTab("lines", new MetroLinesPanel());
        tabbedPane.addTab("trains", new TrainsPanel());
        tabbedPane.addTab("reports", new ReportsPanel());

        frame.setVisible(true);
    }

    private void logoutAction() {
        new LoginFrame();
        frame.setVisible(false);
    }
}
