package utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import models.Admin;
import models.TripSchedule;

public class TripReport extends Reports {

    private ArrayList<TripSchedule> allTrips;
    private ArrayList<TripSchedule> filteredTrips;
    private LocalDate filterDate;
    private String filterLineId;
    private String filterStatus;

    public TripReport(Admin admin, ArrayList<TripSchedule> allTrips, LocalDate filterDate, String filterLineId, String filterStatus) {
        super("Trip Schedule Report", admin);
        this.allTrips = allTrips;
        this.filterDate = filterDate;
        this.filterLineId = filterLineId;
        this.filterStatus = filterStatus;
        this.filteredTrips = new ArrayList<>();
    }

    @Override
    public void generate() {
        filteredTrips.clear();
        if (allTrips == null) {
            return;
        }

        for (TripSchedule trip : allTrips) {
            if (filterDate != null) {
                if (trip.getDepartureTime() == null || !trip.getDepartureTime().toLocalDate().equals(filterDate)) {
                    continue;
                }
            }
            if (filterLineId != null && !filterLineId.isEmpty() && !filterLineId.equalsIgnoreCase("All")) {
                if (trip.getLineId() == null || !trip.getLineId().equalsIgnoreCase(filterLineId)) {
                    continue;
                }
            }
            if (filterStatus != null && !filterStatus.isEmpty() && !filterStatus.equalsIgnoreCase("All")) {
                if (trip.getStatus() == null || !trip.getStatus().equalsIgnoreCase(filterStatus)) {
                    continue;
                }
            }
            filteredTrips.add(trip);
        }
    }

    @Override
    public String formatAsText() {
        String text = buildHeader();
        String dateText = (filterDate != null) ? filterDate.toString() : "All";
        String lineText = (filterLineId != null && !filterLineId.isEmpty()) ? filterLineId : "All";
        String statusText = (filterStatus != null && !filterStatus.isEmpty()) ? filterStatus : "All";
        text += "Date: " + dateText
              + " | Line: " + lineText
              + " | Status: " + statusText + "\n"
              + "------------------------------------------------\n";

        if (filteredTrips.isEmpty()) {
            text += "No trips found.\n";
        } else {
            DateTimeFormatter timeFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            for (TripSchedule t : filteredTrips) {
                text += "Trip ID: " + t.getTripId()
                      + " | Line: " + t.getLineId()
                      + " | Train: " + t.getTrainId() + "\n"
                      + "   Departure: " + t.getDepartureTime().format(timeFmt)
                      + " | Arrival: " + t.getArrivalTime().format(timeFmt)
                      + " | Status: " + t.getStatus() + "\n"
                      + "------------------------------------------------\n";
            }
        }
        text += "Total Trips: " + filteredTrips.size() + "\n";
        return text;
    }

    public ArrayList<TripSchedule> getFilteredTrips() {
        return filteredTrips;
    }
}