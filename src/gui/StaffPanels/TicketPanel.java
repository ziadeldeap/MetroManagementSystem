package gui.StaffPanels;

import gui.Dialogs;
import javax.swing.*;
import models.Ticket;
import utils.FileManager;

public class TicketPanel extends JPanel {
    JButton recordTicketButton = new JButton("Record ticket");
    JButton cancelTicketButton = new JButton("Cancel ticket");

    public TicketPanel() {
        add(recordTicketButton);
        add(cancelTicketButton);

        recordTicketButton.addActionListener(e -> recordTicket());
        cancelTicketButton.addActionListener(e -> cancelTicket());
    }

    private void recordTicket() {
        FileManager.loadTickets();

        JTextField start = new JTextField(), destination = new JTextField(), stations = new JTextField();
        if (!Dialogs.form(this, "record ticket", "start station:", start, "destination station:", destination,
                "number of stations:", stations)) return;

        String newStart = start.getText().trim(), newDestination = destination.getText().trim();
        String newStations = stations.getText().trim();
        if (newStart.isEmpty() || newDestination.isEmpty() || newStations.isEmpty()) {
            Dialogs.error(this, "all fields must be filled");
            return;
        }

        Ticket ticket;
        try {
            ticket = Ticket.issue(newStart, newDestination, Integer.parseInt(newStations));
        } catch (IllegalArgumentException ex) {
            Dialogs.error(this, "number of stations must be from 1 to 39");
            return;
        }

        FileManager.tickets.add(ticket);
        FileManager.saveTickets();

        JOptionPane.showMessageDialog(this, ticket.toString(), "ticket recorded", JOptionPane.INFORMATION_MESSAGE);
    }

    private void cancelTicket() {
        FileManager.loadTickets();

        JTextField Id = new JTextField();
        if (!Dialogs.form(this, "cancel ticket", "The ID of the ticket you want to cancel:", Id)) return;

        int inputId;
        try {
            inputId = Integer.parseInt(Id.getText().trim());
        } catch (NumberFormatException ex) {
            Dialogs.error(this, "Id must be a number");
            return;
        }

        Ticket ticket = Ticket.findTicketById(FileManager.tickets, inputId);
        if (ticket == null) {
            Dialogs.error(this, "Id not found");
            return;
        }
        if (!ticket.cancelAndRefund()) {
            Dialogs.error(this, "only active tickets can be refunded");
            return;
        }

        FileManager.saveTickets();
    }
}
