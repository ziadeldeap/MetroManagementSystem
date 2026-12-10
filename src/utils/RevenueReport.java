package utils;

import java.time.LocalDate;
import java.util.ArrayList;
import models.Admin;
import models.Ticket;

public class RevenueReport extends Reports {

    private ArrayList<Ticket> allTickets;
    private LocalDate startDate;
    private LocalDate endDate;
    private ArrayList<String> ticketTypes;
    private ArrayList<Integer> typeCounts;
    private ArrayList<Double> typeRevenues;
    private double totalRevenue;
    private double refundedAmount;

    public RevenueReport(Admin admin, ArrayList<Ticket> allTickets, LocalDate startDate, LocalDate endDate) {
        super("Revenue Report", admin);
        this.allTickets = allTickets;
        this.startDate = startDate;
        this.endDate = endDate;
        this.ticketTypes = new ArrayList<>();
        this.typeCounts = new ArrayList<>();
        this.typeRevenues = new ArrayList<>();
        this.totalRevenue = 0.0;
        this.refundedAmount = 0.0;
    }

    @Override
    public void generate() {
        ticketTypes.clear();
        typeCounts.clear();
        typeRevenues.clear();
        this.totalRevenue = 0.0;
        this.refundedAmount = 0.0;

        if (allTickets == null) {
            return;
        }

        for (Ticket ticket : allTickets) {
            LocalDate ticketDate = ticket.getIssueDate();
            if (startDate != null && (ticketDate == null || ticketDate.isBefore(startDate))) {
                continue;
            }
            if (endDate != null && (ticketDate == null || ticketDate.isAfter(endDate))) {
                continue;
            }

            double price = ticket.getPrice();
            if (ticket.getStatus() == Ticket.TicketStatus.REFUNDED) {
                refundedAmount += price;
                continue;
            }

            String type = ticket.getTypeName();
            if (ticketTypes.contains(type)) {
                int index = ticketTypes.indexOf(type);
                typeCounts.set(index, typeCounts.get(index) + 1);
                typeRevenues.set(index, typeRevenues.get(index) + price);
            } else {
                ticketTypes.add(type);
                typeCounts.add(1);
                typeRevenues.add(price);
            }

            totalRevenue += price;
        }
    }

    @Override
    public String formatAsText() {
        String text = buildHeader();
        String fromText = (startDate != null) ? startDate.toString() : "All";
        String toText = (endDate != null) ? endDate.toString() : "All";

        text += "Period: From " + fromText + " To " + toText + "\n"
              + "------------------------------------------\n"
              + "Revenue By Ticket Type:\n"
              + "------------------------------------------\n";

        if (ticketTypes.isEmpty()) {
            text += "No revenue recorded in this period.\n";
        } else {
            for (int i = 0; i < ticketTypes.size(); i++) {
                text += ticketTypes.get(i)
                      + " (" + typeCounts.get(i) + " tickets) : "
                      + typeRevenues.get(i) + " EGP\n";
            }
        }

        text += "------------------------------------------\n"
              + "Total Revenue       : " + totalRevenue + " EGP\n"
              + "Refunded (Excluded) : " + refundedAmount + " EGP\n";
        return text;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public ArrayList<String> getTicketTypes() {
        return ticketTypes;
    }

    public ArrayList<Integer> getTypeCounts() {
        return typeCounts;
    }

    public ArrayList<Double> getTypeRevenues() {
        return typeRevenues;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public double getRefundedAmount() {
        return refundedAmount;
    }
}