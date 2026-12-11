package gui.AdminPanels;

import javax.swing.*;
import models.Ticket;
import models.TripSchedule;
import utils.FileManager;

public class ReportsPanel extends JPanel {
    JButton tripReportsButton = new JButton("Trip report");
    JButton ticketReportsButton = new JButton("Tickets report");
    JButton revenueReportsButton = new JButton("Revenue report");

    public ReportsPanel() {
        add(tripReportsButton);
        add(ticketReportsButton);
        add(revenueReportsButton);

        tripReportsButton.addActionListener(e -> tripReport());
        ticketReportsButton.addActionListener(e -> ticketReport());
        revenueReportsButton.addActionListener(e -> revenueReport());
    }

    private void showReport(String title, String text) {
        JOptionPane.showMessageDialog(this, new JScrollPane(new JTextArea(text, 10, 30)), title, JOptionPane.PLAIN_MESSAGE);
    }

    private void tripReport() {
        FileManager.loadSchedules();

        StringBuilder text = new StringBuilder("Total trips: " + FileManager.schedules.size() + "\n\n");
        for (TripSchedule u : FileManager.schedules) text.append(u.toFileString()).append("\n");

        showReport("trip report", text.toString());
    }

    private void ticketReport() {
        FileManager.loadTickets();

        StringBuilder text = new StringBuilder("Total tickets: " + FileManager.tickets.size() + "\n\n");
        for (Ticket.TicketStatus status : Ticket.TicketStatus.values()) {
            long count = FileManager.tickets.stream().filter(t -> t.getStatus() == status).count();
            text.append(status).append("  :  ").append(count).append("\n");
        }

        showReport("tickets report", text.toString());
    }

    private void revenueReport() {
        FileManager.loadTickets();

        double total = FileManager.tickets.stream().filter(t -> t.getStatus() != Ticket.TicketStatus.REFUNDED)
                .mapToDouble(Ticket::getPrice).sum();
        long refunded = FileManager.tickets.stream().filter(t -> t.getStatus() == Ticket.TicketStatus.REFUNDED).count();

        showReport("revenue report", "Tickets sold: " + (FileManager.tickets.size() - refunded)
                + "\nTotal revenue: " + total + "\nRefunded tickets: " + refunded);
    }
}
