package gui.AdminPanels;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import models.Ticket;
import models.TripSchedule;
import utils.FileManager;

public class ReportsPanel extends JPanel {

    // Colors
    private static final Color HEADER = Color.decode("#702D45");
    private static final Color SIDEBAR = Color.decode("#243D63");
    private static final Color PRIMARY = Color.decode("#243D63");
    private static final Color SECONDARY = Color.decode("#E99542");
    private static final Color BACKGROUND = Color.decode("#F2EEE8");
    private static final Color PANEL = Color.WHITE;
    private static final Color TEXT = Color.decode("#34343B");
    private static final Color SUBTEXT = Color.decode("#777777");

    // Components
    private JButton tripReportsButton, ticketReportsButton, revenueReportsButton;
    private JLabel reportTitleLabel;
    private JTextArea reportArea;

    public ReportsPanel() {
        setLayout(new BorderLayout(0, 20));
        setBackground(BACKGROUND);
        setBorder(new EmptyBorder(20, 25, 20, 25));

        createHeader();
        createMainContent();

        tripReportsButton.addActionListener(e -> tripReport());
        ticketReportsButton.addActionListener(e -> ticketReport());
        revenueReportsButton.addActionListener(e -> revenueReport());
    }

    // ================= HEADER =================

    private void createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("Reports");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("View trips, tickets and revenue reports");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(230, 220, 220));

        JPanel text = new JPanel();
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.setBackground(HEADER);
        text.add(title);
        text.add(Box.createVerticalStrut(5));
        text.add(subtitle);

        header.add(text, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);
    }

    // ================= MAIN CONTENT =================

    private void createMainContent() {
        JPanel main = new JPanel(new BorderLayout(0, 20));
        main.setBackground(BACKGROUND);

        main.add(createButtonsPanel(), BorderLayout.NORTH);
        main.add(createReportPanel(), BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);
    }

    // ================= BUTTONS PANEL =================

    private JPanel createButtonsPanel() {
        JPanel card = createCard(new BorderLayout(0, 15));

        JLabel title = new JLabel("Select Report");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.setBackground(PANEL);

        tripReportsButton = createButton("Trip Report", PRIMARY);
        ticketReportsButton = createButton("Tickets Report", SECONDARY);
        revenueReportsButton = createButton("Revenue Report", HEADER);

        buttons.add(tripReportsButton);
        buttons.add(ticketReportsButton);
        buttons.add(revenueReportsButton);

        card.add(title, BorderLayout.NORTH);
        card.add(buttons, BorderLayout.CENTER);

        return card;
    }

    // ================= REPORT PANEL =================

    private JPanel createReportPanel() {
        JPanel card = createCard(new BorderLayout(0, 15));

        reportTitleLabel = new JLabel("Report Details");
        reportTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        reportTitleLabel.setForeground(TEXT);

        reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        reportArea.setForeground(TEXT);
        reportArea.setBackground(BACKGROUND);
        reportArea.setBorder(new EmptyBorder(10, 12, 10, 12));
        reportArea.setText("Choose a report from the buttons above.");

        JScrollPane scroll = new JScrollPane(reportArea);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(215, 210, 205)));

        card.add(reportTitleLabel, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);

        return card;
    }

    // ================= BUTTON =================

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(150, 38));

        return button;
    }

    // ================= REUSABLE CARD =================

    private JPanel createCard(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setBackground(PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 220, 215)),
                new EmptyBorder(20, 20, 20, 20)
        ));
        return panel;
    }

    // ================= SHOW REPORT =================

    private void showReport(String title, String text) {
        reportTitleLabel.setText(title);
        reportArea.setText(text);
        reportArea.setCaretPosition(0);
    }

    // ================= TRIP REPORT =================

    private void tripReport() {
        FileManager.loadSchedules();

        StringBuilder text = new StringBuilder("Total trips: " + FileManager.schedules.size() + "\n\n");
        for (TripSchedule u : FileManager.schedules) text.append(u.toFileString()).append("\n");

        showReport("Trip Report", text.toString());
    }

    // ================= TICKET REPORT =================

    private void ticketReport() {
        FileManager.loadTickets();

        StringBuilder text = new StringBuilder("Total tickets: " + FileManager.tickets.size() + "\n\n");
        for (Ticket.TicketStatus status : Ticket.TicketStatus.values()) {
            long count = FileManager.tickets.stream().filter(t -> t.getStatus() == status).count();
            text.append(status).append("  :  ").append(count).append("\n");
        }

        showReport("Tickets Report", text.toString());
    }

    // ================= REVENUE REPORT =================

    private void revenueReport() {
        FileManager.loadTickets();

        double total = FileManager.tickets.stream().filter(t -> t.getStatus() != Ticket.TicketStatus.REFUNDED)
                .mapToDouble(Ticket::getPrice).sum();
        long refunded = FileManager.tickets.stream().filter(t -> t.getStatus() == Ticket.TicketStatus.REFUNDED).count();

        showReport("Revenue Report", "Tickets sold: " + (FileManager.tickets.size() - refunded)
                + "\nTotal revenue: " + total + "\nRefunded tickets: " + refunded);
    }


}
