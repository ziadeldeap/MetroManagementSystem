package utils;

import java.time.LocalDate;
import java.util.ArrayList;
import models.Admin;
import models.Ticket;

public class RevenueReport extends Reports {
    private ArrayList<Ticket> allTickets;
    private LocalDate startDate;
    private LocalDate endDate;
    private ArrayList<String> ticketTypes = new ArrayList<>();
    private ArrayList<Integer> typeCounts = new ArrayList<>();
    private ArrayList<Double> typeRevenues = new ArrayList<>();
    private double totalRevenue;
    private double refundedAmount;

    public RevenueReport(Admin admin, ArrayList<Ticket> allTickets, LocalDate startDate, LocalDate endDate) {
        super("Revenue Report", admin);
        this.allTickets = allTickets;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    @Override
    public void generate() {
        ticketTypes.clear();
        typeCounts.clear();
        typeRevenues.clear();
        totalRevenue = 0.0;
        refundedAmount = 0.0;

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

            int index = ticketTypes.indexOf(ticket.getTypeName());
            if (index >= 0) {
                typeCounts.set(index, typeCounts.get(index) + 1);
                typeRevenues.set(index, typeRevenues.get(index) + price);
            } else {
                ticketTypes.add(ticket.getTypeName());
                typeCounts.add(1);
                typeRevenues.add(price);
            }
            totalRevenue += price;
        }
    }

    @Override
    public String formatAsText() {
        StringBuilder text = new StringBuilder(buildHeader());
        String fromText = (startDate != null) ? startDate.toString() : "All";
        String toText = (endDate != null) ? endDate.toString() : "All";

        text.append("Period: From ").append(fromText).append(" To ").append(toText).append("\n")
                .append("------------------------------------------\n")
                .append("Revenue By Ticket Type:\n")
                .append("------------------------------------------\n");

        if (ticketTypes.isEmpty()) {
            text.append("No revenue recorded in this period.\n");
        } else {
            for (int i = 0; i < ticketTypes.size(); i++) {
                text.append(ticketTypes.get(i))
                        .append(" (").append(typeCounts.get(i)).append(" tickets) : ")
                        .append(typeRevenues.get(i)).append(" EGP\n");
            }
        }

        text.append("------------------------------------------\n")
                .append("Total Revenue       : ").append(totalRevenue).append(" EGP\n")
                .append("Refunded (Excluded) : ").append(refundedAmount).append(" EGP\n");
        return text.toString();
    }

    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public ArrayList<String> getTicketTypes() { return ticketTypes; }
    public ArrayList<Integer> getTypeCounts() { return typeCounts; }
    public ArrayList<Double> getTypeRevenues() { return typeRevenues; }
    public double getTotalRevenue() { return totalRevenue; }
    public double getRefundedAmount() { return refundedAmount; }
}
