package models;

import java.util.ArrayList;
import java.util.List;

public class MetroLine {
    private String lineId;
    private String lineName;
    private ArrayList<Station> stations;

    public MetroLine() {
        this.stations = new ArrayList<>();
    }

    public MetroLine(String lineId, String lineName) {
        this.lineId = lineId;
        this.lineName = lineName;
        this.stations = new ArrayList<>();
    }

    public MetroLine(String lineId, String lineName, ArrayList<Station> stations) {
        this.lineId = lineId;
        this.lineName = lineName;
        this.stations = (stations != null) ? stations : new ArrayList<>();
    }

    public String getLineId() { return lineId; }
    public void setLineId(String lineId) { this.lineId = lineId; }
    public String getLineName() { return lineName; }
    public void setLineName(String lineName) { this.lineName = lineName; }
    public ArrayList<Station> getStations() { return stations; }

    public void setStations(ArrayList<Station> stations) {
        this.stations = (stations != null) ? stations : new ArrayList<>();
    }

    public boolean addStation(Station s) {
        if (s == null || s.getStationId() == null) {
            return false;
        }
        for (Station existing : stations) {
            if (existing.getStationId().equalsIgnoreCase(s.getStationId())) {
                return false;
            }
        }
        stations.add(s);
        return true;
    }

    public boolean removeStation(String stationId) {
        for (int i = 0; i < stations.size(); i++) {
            if (stationId != null && stationId.equalsIgnoreCase(stations.get(i).getStationId())) {
                stations.remove(i);
                return true;
            }
        }
        return false;
    }

    // Number of stops between two stations, or -1 if one of them is not on the line.
    public int getStationCountBetween(String startId, String endId) {
        int start = indexOf(startId);
        int end = indexOf(endId);
        return (start == -1 || end == -1) ? -1 : Math.abs(end - start);
    }

    private int indexOf(String stationId) {
        for (int i = 0; i < stations.size(); i++) {
            Station s = stations.get(i);
            if (s != null && s.getStationId() != null && stationId != null
                    && stationId.equalsIgnoreCase(s.getStationId())) {
                return i;
            }
        }
        return -1;
    }

    public static MetroLine findLineById(ArrayList<MetroLine> availableLines, String lineId) {
        if (availableLines == null) {
            return null;
        }
        for (MetroLine l : availableLines) {
            if (l != null && l.getLineId() != null && lineId.equalsIgnoreCase(l.getLineId())) {
                return l;
            }
        }
        return null;
    }

    public String toFileString() {
        ArrayList<String> ids = new ArrayList<>();
        for (Station s : stations) {
            if (s != null) {
                ids.add(s.getStationId());
            }
        }
        return lineId + "|" + lineName + "|" + String.join(",", ids);
    }

    public static MetroLine fromFileString(String line, List<Station> availableStations) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }

        String[] parts = line.split("\\|", -1);
        if (parts.length < 2) {
            throw new IllegalArgumentException("Invalid metro line data: " + line);
        }

        ArrayList<Station> loadedStations = new ArrayList<>();
        if (parts.length >= 3) {
            for (String rawId : parts[2].split(",")) {
                String cleanId = rawId.trim();
                if (cleanId.isEmpty()) {
                    continue;
                }
                Station matched = findStation(availableStations, cleanId);
                loadedStations.add(matched != null ? matched : new Station(cleanId, cleanId, ""));
            }
        }

        return new MetroLine(parts[0].trim(), parts[1].trim(), loadedStations);
    }

    public static MetroLine fromFileString(String line) {
        return fromFileString(line, null);
    }

    private static Station findStation(List<Station> availableStations, String stationId) {
        if (availableStations == null) {
            return null;
        }
        for (Station s : availableStations) {
            if (s != null && stationId.equalsIgnoreCase(s.getStationId())) {
                return s;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return lineId + " - " + lineName;
    }
}
