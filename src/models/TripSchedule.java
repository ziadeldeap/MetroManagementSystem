package models;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class TripSchedule {
    private String tripId;
    private String trainId;
    private String lineId;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private String status;

    public TripSchedule(String tripId, String trainId, String lineId,
                        LocalDateTime departureTime, LocalDateTime arrivalTime, String status) {
        this.tripId = tripId;
        this.trainId = trainId;
        this.lineId = lineId;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = status;
    }

    public String getTripId() { return tripId; }
    public String getTrainId() { return trainId; }
    public String getLineId() { return lineId; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public String getStatus() { return status; }

    public void setTrainId(String trainId) { this.trainId = trainId; }
    public void setLineId(String lineId) { this.lineId = lineId; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public void setStatus(String status) { this.status = status; }

    public void updateSchedule(LocalDateTime newDepartureTime, LocalDateTime newArrivalTime, String newStatus) {
        this.departureTime = newDepartureTime;
        this.arrivalTime = newArrivalTime;
        this.status = newStatus;
    }

    public void cancelTrip() {
        this.status = "Cancelled";
    }

    public boolean conflictsWith(TripSchedule other) {
        if (!this.trainId.equals(other.trainId)) {
            return false;
        }
        if (this.status.equalsIgnoreCase("Cancelled") || other.status.equalsIgnoreCase("Cancelled")) {
            return false;
        }
        return this.departureTime.isBefore(other.arrivalTime) && this.arrivalTime.isAfter(other.departureTime);
    }

    public static TripSchedule findTripById(ArrayList<TripSchedule> availableTrips, String tripId) {
        if (availableTrips == null) {
            return null;
        }
        for (TripSchedule t : availableTrips) {
            if (t != null && t.getTripId() != null && tripId.equalsIgnoreCase(t.getTripId())) {
                return t;
            }
        }
        return null;
    }

    public String toFileString() {
        return tripId + "|" + trainId + "|" + lineId + "|" + departureTime + "|" + arrivalTime + "|" + status;
    }

    public static TripSchedule fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 6) {
            return null;
        }
        return new TripSchedule(parts[0], parts[1], parts[2],
                LocalDateTime.parse(parts[3]), LocalDateTime.parse(parts[4]), parts[5]);
    }
}
