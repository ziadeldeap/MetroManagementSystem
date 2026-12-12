package gui;

import gui.StaffPanels.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import models.Staff;

public class StaffDashboard {

    private final Color HEADER = Color.decode("#702D45");
    private final Color NAVY = Color.decode("#243D63");
    private final Color ORANGE = Color.decode("#E99542");
    private final Color CREAM = Color.decode("#F2EEE8");

    JFrame frame = new JFrame("Staff Dashboard");

    CardLayout cardLayout = new CardLayout();
    JPanel pages = new JPanel(cardLayout);
    JPanel sidebar = new JPanel();

    ArrayList<JButton> navButtons = new ArrayList<>();

    JButton logoutButton = new JButton("Logout");

    public StaffDashboard(Staff staff) {

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 800);
        frame.setMinimumSize(new Dimension(1000, 650));
        frame.setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER);
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("Metro Management System - Staff");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        logoutButton.setBackground(ORANGE);
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFont(new Font("Arial", Font.BOLD, 14));
        logoutButton.setFocusPainted(false);
        logoutButton.setBorderPainted(false);
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        header.add(title, BorderLayout.CENTER);
        header.add(logoutButton, BorderLayout.EAST);

        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(NAVY);
        sidebar.setPreferredSize(new Dimension(190, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel menuTitle = new JLabel("  STAFF MENU");
        menuTitle.setForeground(Color.LIGHT_GRAY);
        menuTitle.setFont(new Font("Arial", Font.BOLD, 14));
        menuTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(menuTitle);
        sidebar.add(Box.createVerticalStrut(25));

        addPage("Profile", new StaffProfilePanel(staff));
        addPage("Tickets", new TicketPanel());
        addPage("Schedules", new SchedulePanel());

        selectPage(0);

        JPanel center = new JPanel(new BorderLayout());
        center.add(sidebar, BorderLayout.WEST);
        center.add(pages, BorderLayout.CENTER);

        frame.add(header, BorderLayout.NORTH);
        frame.add(center, BorderLayout.CENTER);

        logoutButton.addActionListener(e -> logoutAction());

        frame.setLocationRelativeTo(null);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setVisible(true);
    }

    private void addPage(String name, JPanel panel) {

        pages.add(panel, name);

        JButton button = new JButton("   " + name);

        button.setMaximumSize(new Dimension(170, 45));
        button.setPreferredSize(new Dimension(170, 45));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(NAVY);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> {
            cardLayout.show(pages, name);
            selectPage(navButtons.indexOf(button));
        });

        navButtons.add(button);
        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(8));
    }

    private void selectPage(int index) {

        for (int i = 0; i < navButtons.size(); i++) {
            navButtons.get(i).setBackground(
                i == index ? HEADER : NAVY
            );
        }
    }

    private void logoutAction() {
        new LoginFrame().setVisible(true);
        frame.dispose();
    }
}