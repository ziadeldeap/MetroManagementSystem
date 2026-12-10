package utils;

import java.util.ArrayList;
import models.Admin;
import models.Ticket;

public class TicketReport extends Reports {
    private ArrayList<Ticket> allTickets;
    private ArrayList<String> journeys;
    private ArrayList<Integer> counts;
    private int totalSoldTickets;
    private int totalRefundTickets;

    public TicketReport(Admin admin, ArrayList<Ticket> allTickets) {
        super("Tickets Sales Report", admin);
        this.allTickets = allTickets;
        this.journeys = new ArrayList<>();
        this.counts = new ArrayList<>();
        this.totalSoldTickets = 0;
        this.totalRefundTickets = 0;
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
            if (journeys.contains(journey)) {
                int index = journeys.indexOf(journey);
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
        String text = buildHeader();
        text += "Tickets Sold Per Journey:\n"
              + "------------------------------------------\n";
        if (journeys.isEmpty()) {
            text += "No Sold Tickets Found.\n";
        } else {
            for (int i = 0; i < journeys.size(); i++) {
                text += journeys.get(i) + " : " + counts.get(i) + " tickets\n";
            }
        }
        text += "------------------------------------------\n"
              + "Total Sold Tickets  : " + totalSoldTickets + "\n"
              + "Refunded            : " + totalRefundTickets + "\n";
        return text;
    }

    public ArrayList<String> getJourneys() {
        return journeys;
    }

    public ArrayList<Integer> getCounts() {
        return counts;
    }

    public int getTotalSoldTickets() {
        return totalSoldTickets;
    }

    public int getTotalRefundTickets() {
        return totalRefundTickets;
    }
}