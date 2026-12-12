
package gui;

import gui.AdminPanels.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import models.Admin;

public class AdminDashboard {

    private final Color HEADER = Color.decode("#702D45");
    private final Color NAVY = Color.decode("#243D63");
    private final Color ORANGE = Color.decode("#E99542");
    private final Color CREAM = Color.decode("#F2EEE8");

    JFrame frame = new JFrame("Admin Dashboard");

    CardLayout cardLayout = new CardLayout();
    JPanel pages = new JPanel(cardLayout);
    JPanel sidebar = new JPanel();

    ArrayList<JButton> navButtons = new ArrayList<>();

    JButton logoutButton = new JButton("Logout");

    AdminDashboard(Admin admin) {

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 800);
        frame.setMinimumSize(new Dimension(1000, 650));
        frame.setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER);
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("Metro Management System");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        logoutButton.setBackground(ORANGE);
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFont(new Font("Arial", Font.BOLD, 14));
        logoutButton.setFocusPainted(false);
        logoutButton.setBorderPainted(false);

        header.add(title, BorderLayout.CENTER);
        header.add(logoutButton, BorderLayout.EAST);

        // Sidebar
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(NAVY);
        sidebar.setPreferredSize(new Dimension(190, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel menuTitle = new JLabel("  MAIN MENU");
        menuTitle.setForeground(Color.LIGHT_GRAY);
        menuTitle.setFont(new Font("Arial", Font.BOLD, 14));
        menuTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(menuTitle);
        sidebar.add(Box.createVerticalStrut(25));

        // Pages and buttons
        addPage("Profile", new ProfilePanel(admin));
        addPage("Stations", new StationsPanel());
        addPage("Lines", new MetroLinesPanel());
        addPage("Trains", new TrainsPanel());
        addPage("Reports", new ReportsPanel());

        selectPage(0);

        // Main layout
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
        new LoginFrame().setVisible(true);;
        frame.dispose();
    }
}
