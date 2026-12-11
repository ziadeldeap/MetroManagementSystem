package utils;

import java.util.ArrayList;
import models.Admin;
import models.Ticket;

public class TicketReport extends Reports {
    private ArrayList<Ticket> allTickets;
    private ArrayList<String> journeys = new ArrayList<>();
    private ArrayList<Integer> counts = new ArrayList<>();
    private int totalSoldTickets;
    private int totalRefundTickets;

    public TicketReport(Admin admin, ArrayList<Ticket> allTickets) {
        super("Tickets Sales Report", admin);
        this.allTickets = allTickets;
    }

    @Override
    public void generate() {
        journeys.clear();
        counts.clear();
        totalSoldTickets = 0;
        totalRefundTickets = 0;

        if (allTickets == null) {
            return;
        }

        for (Ticket ticket : allTickets) {
            if (ticket.getStatus() == Ticket.TicketStatus.REFUNDED) {
                totalRefundTickets++;
                continue;
            }

            String journey = ticket.getStart() + " -> " + ticket.getDestination();
            int index = journeys.indexOf(journey);
            if (index >= 0) {
                counts.set(index, counts.get(index) + 1);
            } else {
                journeys.add(journey);
                counts.add(1);
            }
            totalSoldTickets++;
        }
    }

    @Override
    public String formatAsText() {
        StringBuilder text = new StringBuilder(buildHeader());
        text.append("Tickets Sold Per Journey:\n")
                .append("------------------------------------------\n");

        if (journeys.isEmpty()) {
            text.append("No Sold Tickets Found.\n");
        } else {
            for (int i = 0; i < journeys.size(); i++) {
                text.append(journeys.get(i)).append(" : ").append(counts.get(i)).append(" tickets\n");
            }
        }

        text.append("------------------------------------------\n")
                .append("Total Sold Tickets  : ").append(totalSoldTickets).append("\n")
                .append("Refunded            : ").append(totalRefundTickets).append("\n");
        return text.toString();
    }

    public ArrayList<String> getJourneys() { return journeys; }
    public ArrayList<Integer> getCounts() { return counts; }
    public int getTotalSoldTickets() { return totalSoldTickets; }
    public int getTotalRefundTickets() { return totalRefundTickets; }
}
