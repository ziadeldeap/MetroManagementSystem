package gui.AdminPanels;

import gui.Dialogs;
import javax.swing.*;
import java.awt.*;
import models.Station;
import utils.FileManager;

public class StationsPanel extends JPanel {
    private final JButton createStationButton = new JButton("Add station");
    private final JButton updateStationButton = new JButton("Update station");
    private final JButton deleteStationButton = new JButton("Delete station");
    private final JButton listAllStationsButton = new JButton("List stations");
    private final JButton searchStationButton = new JButton("Search for station");

    public StationsPanel() {
        add(createStationButton);
        add(updateStationButton);
        add(deleteStationButton);
        add(listAllStationsButton);
        add(searchStationButton);

        createStationButton.addActionListener(e -> addStation());
        updateStationButton.addActionListener(e -> updateStation());
        deleteStationButton.addActionListener(e -> deleteStation());
        listAllStationsButton.addActionListener(e -> listStations());
        searchStationButton.addActionListener(e -> searchStation());
    }

    private int indexOfStation(String stationId) {
        for (int i = 0; i < FileManager.stations.size(); i++) {
            if (FileManager.stations.get(i).getStationId().contentEquals(stationId)) {
                return i;
            }
        }
        return -1;
    }

    private void addStation() {
        FileManager.loadStations();

        JTextField Id = new JTextField(), name = new JTextField(), location = new JTextField();
        if (!Dialogs.form(this, "add station", "station's Id:", Id, "station's name:", name,
                "station's location:", location)) return;

        String newId = Id.getText().trim(), newName = name.getText().trim();
        String newLocation = location.getText().trim();

        if (newName.isEmpty() || newId.isEmpty() || newLocation.isEmpty()) {
            Dialogs.error(this, "all fields must be filled");
        } else if (null != Station.findStationById(FileManager.stations, newId)) {
            Dialogs.error(this, "Id already exists");
        } else {
            FileManager.stations.add(new Station(newId, newName, newLocation));
            FileManager.saveStations();
        }
    }

    private void updateStation() {
        FileManager.loadStations();

        JTextField Id = new JTextField();
        if (!Dialogs.form(this, "update station", "The ID of the station you want to update:", Id)) return;

        String inputId = Id.getText().trim();
        if (inputId.isEmpty()) {
            Dialogs.error(this, "an Id must be entered");
            return;
        }
        if (null == Station.findStationById(FileManager.stations, inputId)) {
            Dialogs.error(this, "Id not found");
            return;
        }

        int pos = indexOfStation(inputId);
        if (pos < 0) {
            FileManager.saveStations();
            return;
        }

        Station station = FileManager.stations.get(pos);
        JTextField name = new JTextField(station.getName());
        JTextField location = new JTextField(station.getLocation());
        if (!Dialogs.form(this, "new station info", "Enter new name:", name,
                "Enter new location:", location)) {
            FileManager.saveStations();
            return;
        }

        String newName = name.getText().trim(), newLocation = location.getText().trim();
        if (newName.isEmpty() || newLocation.isEmpty()) {
            Dialogs.error(this, "one or more fields are empty");
            return;
        }

        FileManager.stations.set(pos, new Station(inputId, newName, newLocation));
        FileManager.saveStations();
    }

    private void deleteStation() {
        FileManager.loadStations();

        JTextField Id = new JTextField();
        if (!Dialogs.form(this, "delete station", "The ID of the station you want to delete:", Id)) return;

        String inputId = Id.getText().trim();
        if (inputId.isEmpty()) {
            Dialogs.error(this, "an Id must be entered");
            return;
        }
        if (null == Station.findStationById(FileManager.stations, inputId)) {
            Dialogs.error(this, "Id not found");
            return;
        }

        int pos = indexOfStation(inputId);
        if (pos >= 0) {
            FileManager.stations.remove(pos);
        }
        FileManager.saveStations();
    }

    private void listStations() {
        FileManager.loadStations();

        JPanel listStationsPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        listStationsPanel.add(new JLabel("Id  ,  Station name   ,   Location"));
        for (Station u : FileManager.stations) {
            listStationsPanel.add(new JLabel(u.toFileString()));
        }

        JOptionPane.showMessageDialog(this, listStationsPanel, "list stations", JOptionPane.PLAIN_MESSAGE);
    }

    private void searchStation() {
        FileManager.loadStations();

        JTextField Id = new JTextField();
        if (!Dialogs.form(this, "search for station", "The ID of the station you want:", Id)) return;

        String inputId = Id.getText().trim();
        if (inputId.isEmpty()) {
            Dialogs.error(this, "an Id must be entered");
            return;
        }
        if (null == Station.findStationById(FileManager.stations, inputId)) {
            Dialogs.error(this, "Id not found");
            return;
        }

        int pos = indexOfStation(inputId);
        if (pos >= 0) {
            JOptionPane.showMessageDialog(this, FileManager.stations.get(pos).toFileString(),
                    "station info", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
