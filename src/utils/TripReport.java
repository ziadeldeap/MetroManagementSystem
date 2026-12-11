package utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import models.Admin;
import models.TripSchedule;

public class TripReport extends Reports {
    private ArrayList<TripSchedule> allTrips;
    private ArrayList<TripSchedule> filteredTrips = new ArrayList<>();
    private LocalDate filterDate;
    private String filterLineId;
    private String filterStatus;

    public TripReport(Admin admin, ArrayList<TripSchedule> allTrips,
                      LocalDate filterDate, String filterLineId, String filterStatus) {
        super("Trip Schedule Report", admin);
        this.allTrips = allTrips;
        this.filterDate = filterDate;
        this.filterLineId = filterLineId;
        this.filterStatus = filterStatus;
    }

    @Override
    public void generate() {
        filteredTrips.clear();
        if (allTrips == null) {
            return;
        }

        for (TripSchedule trip : allTrips) {
            if (filterDate != null
                    && (trip.getDepartureTime() == null || !trip.getDepartureTime().toLocalDate().equals(filterDate))) {
                continue;
            }
            if (isSet(filterLineId)
                    && (trip.getLineId() == null || !trip.getLineId().equalsIgnoreCase(filterLineId))) {
                continue;
            }
            if (isSet(filterStatus)
                    && (trip.getStatus() == null || !trip.getStatus().equalsIgnoreCase(filterStatus))) {
                continue;
            }
            filteredTrips.add(trip);
        }
    }

    // A filter counts as set when it is a real value, not empty and not "All".
    private boolean isSet(String filter) {
        return filter != null && !filter.isEmpty() && !filter.equalsIgnoreCase("All");
    }

    @Override
    public String formatAsText() {
        StringBuilder text = new StringBuilder(buildHeader());
        text.append("Date: ").append(filterDate != null ? filterDate.toString() : "All")
                .append(" | Line: ").append(filterLineId == null || filterLineId.isEmpty() ? "All" : filterLineId)
                .append(" | Status: ").append(filterStatus == null || filterStatus.isEmpty() ? "All" : filterStatus)
                .append("\n------------------------------------------------\n");

        if (filteredTrips.isEmpty()) {
            text.append("No trips found.\n");
        } else {
            DateTimeFormatter timeFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            for (TripSchedule t : filteredTrips) {
                text.append("Trip ID: ").append(t.getTripId())
                        .append(" | Line: ").append(t.getLineId())
                        .append(" | Train: ").append(t.getTrainId()).append("\n")
                        .append("   Departure: ").append(t.getDepartureTime().format(timeFmt))
                        .append(" | Arrival: ").append(t.getArrivalTime().format(timeFmt))
                        .append(" | Status: ").append(t.getStatus()).append("\n")
                        .append("------------------------------------------------\n");
            }
        }

        text.append("Total Trips: ").append(filteredTrips.size()).append("\n");
        return text.toString();
    }

    public ArrayList<TripSchedule> getFilteredTrips() { return filteredTrips; }
}
