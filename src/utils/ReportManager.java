package utils;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import models.Admin;

public class ReportManager {

    public static RevenueReport createRevenueReport(Admin admin, LocalDate startDate, LocalDate endDate) {
        RevenueReport report = new RevenueReport(admin, FileManager.tickets, startDate, endDate);
        report.generate();
        return report;
    }

    public static TicketReport createTicketReport(Admin admin) {
        TicketReport report = new TicketReport(admin, FileManager.tickets);
        report.generate();
        return report;
    }

    public static TripReport createTripReport(Admin admin, LocalDate date, String lineId, String status) {
        TripReport report = new TripReport(admin, FileManager.schedules, date, lineId, status);
        report.generate();
        return report;
    }

    public static boolean exportReportToFile(Reports report, String fileName) {
        if (report == null) {
            return false;
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(report.formatAsText());
            return true;
        } catch (IOException e) {
            System.out.println("Error exporting report: " + e.getMessage());
            return false;
        }
    }
}