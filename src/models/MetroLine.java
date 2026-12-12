package models;

import java.util.ArrayList;
import java.util.List;

public class MetroLine {

    private String lineId;
    private String lineName;
    private ArrayList<Station> stations;
    private ArrayList<ArrayList<Station>> branches;

    public MetroLine() {
        stations = new ArrayList<>();
        branches = new ArrayList<>();
    }

    public MetroLine(String lineId, String lineName) {
        this.lineId = lineId;
        this.lineName = lineName;
        stations = new ArrayList<>();
        branches = new ArrayList<>();
    }

    public MetroLine(String lineId, String lineName,
                     ArrayList<Station> stations) {
        this.lineId = lineId;
        this.lineName = lineName;
        this.stations = (stations != null)
                ? stations : new ArrayList<>();
        branches = new ArrayList<>();
    }

    public String getLineId() {
        return lineId;
    }

    public void setLineId(String lineId) {
        this.lineId = lineId;
    }

    public String getLineName() {
        return lineName;
    }

    public void setLineName(String lineName) {
        this.lineName = lineName;
    }

    public ArrayList<Station> getStations() {
        return stations;
    }

    public void setStations(ArrayList<Station> stations) {
        this.stations = (stations != null)
                ? stations : new ArrayList<>();
    }

    public ArrayList<ArrayList<Station>> getBranches() {
        return branches;
    }

    public void setBranches(ArrayList<ArrayList<Station>> branches) {
        this.branches = (branches != null)
                ? branches : new ArrayList<>();
    }

    // Add station to the main route
    public boolean addStation(Station s) {
        if (s == null || s.getStationId() == null) {
            return false;
        }

        for (Station existing : stations) {
            if (existing.getStationId().equalsIgnoreCase(
                    s.getStationId())) {
                return false;
            }
        }

        stations.add(s);
        return true;
    }
    //add to branch
    public boolean addStationToBranch(int branchIndex, Station s) {

    if (branchIndex < 0 || branchIndex >= branches.size()
            || s == null || s.getStationId() == null) {
        return false;
    }

    ArrayList<Station> branch = branches.get(branchIndex);

    for (Station existing : branch) {
        if (existing.getStationId().equalsIgnoreCase(s.getStationId())) {
            return false;
        }
    }

    branch.add(s);
    return true;
}
    //remove from branch
    public boolean removeStationFromBranch(int branchIndex, String stationId) {

    if (branchIndex < 0 || branchIndex >= branches.size()
            || stationId == null) {
        return false;
    }

    ArrayList<Station> branch = branches.get(branchIndex);

    for (int i = 0; i < branch.size(); i++) {
        Station existing = branch.get(i);

        if (existing != null && existing.getStationId() != null
                && stationId.equalsIgnoreCase(existing.getStationId())) {

            branch.remove(i);
            return true;
        }
    }

    return false;
}

    //reorder in branch
    public boolean reorderStationInBranch(int branchIndex,String stationId, int newPosition) {
    if (branchIndex < 0 || branchIndex >= branches.size()) {
        return false;
    }
    ArrayList<Station> branch = branches.get(branchIndex);
    if (newPosition < 1 || newPosition > branch.size()) {
        return false;
    }
    int oldPosition = -1;
    for (int i = 0; i < branch.size(); i++) {
        if (branch.get(i).getStationId().equalsIgnoreCase(stationId)) {
            oldPosition = i;
            break;
        }
    }
    if (oldPosition == -1) {
        return false;
    }
    Station station = branch.remove(oldPosition);
    branch.add(newPosition - 1, station);
    return true;
}
    // Remove station from the main route
    public boolean removeStation(String stationId) {
        for (int i = 0; i < stations.size(); i++) {
            if (stationId != null
                    && stationId.equalsIgnoreCase(
                            stations.get(i).getStationId())) {
                stations.remove(i);
                return true;
            }
        }
        return false;
    }

    // Add a new branch
    public boolean addBranch(ArrayList<Station> branch) {
        if (branch == null || branch.isEmpty()) {
            return false;
        }

        for (Station s : branch) {
            if (s == null || s.getStationId() == null) {
                return false;
            }
        }

        branches.add(new ArrayList<>(branch));
        return true;
    }

    // Remove a branch using its index
    public boolean removeBranch(int index) {
        if (index < 0 || index >= branches.size()) {
            return false;
        }

        branches.remove(index);
        return true;
    }

    // Get the complete route of a branch
    public ArrayList<Station> getRouteForBranch(int index) {
        if (index < 0 || index >= branches.size()) {
            return new ArrayList<>();
        }

        ArrayList<Station> route = new ArrayList<>(stations);
        ArrayList<Station> branch = branches.get(index);

        int start = 0;

        // Avoid repeating the shared station
        if (!route.isEmpty() && !branch.isEmpty()
                && route.get(route.size() - 1).getStationId()
                .equalsIgnoreCase(branch.get(0).getStationId())) {
            start = 1;
        }

        for (int i = start; i < branch.size(); i++) {
            route.add(branch.get(i));
        }

        return route;
    }

    // Number of stops between two stations in the main route
    public int getStationCountBetween(String startId, String endId) {
        int start = indexOf(startId);
        int end = indexOf(endId);

        return (start == -1 || end == -1)
                ? -1 : Math.abs(end - start);
    }

    private int indexOf(String stationId) {
        for (int i = 0; i < stations.size(); i++) {
            Station s = stations.get(i);

            if (s != null && s.getStationId() != null
                    && stationId != null
                    && stationId.equalsIgnoreCase(s.getStationId())) {
                return i;
            }
        }

        return -1;
    }

    public static MetroLine findLineById(
            ArrayList<MetroLine> availableLines, String lineId) {

        if (availableLines == null || lineId == null) {
            return null;
        }

        for (MetroLine l : availableLines) {
            if (l != null && l.getLineId() != null
                    && lineId.equalsIgnoreCase(l.getLineId())) {
                return l;
            }
        }

        return null;
    }

    // Save line data to file
    public String toFileString() {

        ArrayList<String> mainIds = new ArrayList<>();

        for (Station s : stations) {
            if (s != null) {
                mainIds.add(s.getStationId());
            }
        }

        ArrayList<String> branchIds = new ArrayList<>();

        for (ArrayList<Station> branch : branches) {
            ArrayList<String> ids = new ArrayList<>();

            for (Station s : branch) {
                if (s != null) {
                    ids.add(s.getStationId());
                }
            }

            branchIds.add(String.join(",", ids));
        }

        return lineId + "|" + lineName + "|"
                + String.join(",", mainIds) + "|"
                + String.join(";", branchIds);
    }

    // Load line data from file
    public static MetroLine fromFileString(
            String line, List<Station> availableStations) {

        if (line == null || line.trim().isEmpty()) {
            return null;
        }

        String[] parts = line.split("\\|", -1);

        if (parts.length < 2) {
            throw new IllegalArgumentException(
                    "Invalid metro line data: " + line);
        }

        ArrayList<Station> loadedStations =
                loadStationIds(parts.length >= 3 ? parts[2] : "",
                        availableStations);

        MetroLine metroLine = new MetroLine(
                parts[0].trim(),
                parts[1].trim(),
                loadedStations);

        // Load branches if they exist
        if (parts.length >= 4 && !parts[3].trim().isEmpty()) {

            String[] savedBranches = parts[3].split(";");

            for (String savedBranch : savedBranches) {
                ArrayList<Station> branch =
                        loadStationIds(savedBranch, availableStations);

                if (!branch.isEmpty()) {
                    metroLine.addBranch(branch);
                }
            }
        }

        return metroLine;
    }

    public static MetroLine fromFileString(String line) {
        return fromFileString(line, null);
    }

    private static ArrayList<Station> loadStationIds(
            String savedIds, List<Station> availableStations) {

        ArrayList<Station> result = new ArrayList<>();

        if (savedIds == null || savedIds.trim().isEmpty()) {
            return result;
        }

        for (String rawId : savedIds.split(",")) {

            String cleanId = rawId.trim();

            if (cleanId.isEmpty()) {
                continue;
            }

            Station matched = findStation(
                    availableStations, cleanId);

            result.add(matched != null
                    ? matched : new Station(cleanId, cleanId, ""));
        }

        return result;
    }

    private static Station findStation(
            List<Station> availableStations, String stationId) {

        if (availableStations == null) {
            return null;
        }

        for (Station s : availableStations) {
            if (s != null && stationId.equalsIgnoreCase(
                    s.getStationId())) {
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