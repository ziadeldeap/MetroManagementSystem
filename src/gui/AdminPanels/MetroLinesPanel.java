package gui.AdminPanels;

import gui.Dialogs;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.stream.Collectors;
import models.MetroLine;
import models.Station;
import utils.FileManager;

public class MetroLinesPanel extends JPanel {
    JButton createLineButton = new JButton("Add line");
    JButton updateLineButton = new JButton("Update line");
    JButton addStationToLineButton = new JButton("Add station to line");
    JButton removeStationFromLineButton = new JButton("Remove station from line");
    JButton reorderLineStationsButton = new JButton("Reorder stations");
    JButton listLineButton = new JButton("List lines");

    public MetroLinesPanel() {
        add(createLineButton);
        add(updateLineButton);
        add(addStationToLineButton);
        add(removeStationFromLineButton);
        add(reorderLineStationsButton);
        add(listLineButton);

        createLineButton.addActionListener(e -> addLine());
        updateLineButton.addActionListener(e -> updateLine());
        addStationToLineButton.addActionListener(e -> addRemoveStation(true));
        removeStationFromLineButton.addActionListener(e -> addRemoveStation(false));
        reorderLineStationsButton.addActionListener(e -> reorderStations());
        listLineButton.addActionListener(e -> listLines());
    }

    private void addLine() {
        FileManager.loadLines();

        JTextField Id = new JTextField(), name = new JTextField();
        if (!Dialogs.form(this, "add line", "line's Id:", Id, "line's name:", name)) return;

        String newId = Id.getText().trim(), newName = name.getText().trim();
        if (newId.isEmpty() || newName.isEmpty()) Dialogs.error(this, "all fields must be filled");
        else if (null != MetroLine.findLineById(FileManager.lines, newId)) Dialogs.error(this, "Id already exists");
        else {
            FileManager.lines.add(new MetroLine(newId, newName));
            FileManager.saveLines();
        }
    }

    private void updateLine() {
        FileManager.loadLines();

        JTextField Id = new JTextField();
        if (!Dialogs.form(this, "update line", "The ID of the line you want to update:", Id)) return;

        MetroLine line = MetroLine.findLineById(FileManager.lines, Id.getText().trim());
        if (line == null) { Dialogs.error(this, "Id not found"); return; }

        JTextField name = new JTextField(line.getLineName());
        if (!Dialogs.form(this, "new line info", "Enter new name:", name)) return;
        if (name.getText().trim().isEmpty()) { Dialogs.error(this, "name cannot be empty"); return; }

        line.setLineName(name.getText().trim());
        FileManager.saveLines();
    }

    private void addRemoveStation(boolean add) {
        FileManager.loadStations();
        FileManager.loadLines();

        JTextField lineId = new JTextField(), stationId = new JTextField();
        if (!Dialogs.form(this, add ? "add station to line" : "remove station from line",
                "line's Id:", lineId, "station's Id:", stationId)) return;

        MetroLine line = MetroLine.findLineById(FileManager.lines, lineId.getText().trim());
        if (line == null) { Dialogs.error(this, "line Id not found"); return; }

        String sId = stationId.getText().trim();
        if (add) {
            Station station = Station.findStationById(FileManager.stations, sId);
            if (station == null) { Dialogs.error(this, "station Id not found"); return; }
            if (!line.addStation(station)) { Dialogs.error(this, "station is already on this line"); return; }
        } else if (!line.removeStation(sId)) {
            Dialogs.error(this, "station is not on this line");
            return;
        }

        FileManager.saveLines();
    }

    private void reorderStations() {
        FileManager.loadLines();

        JTextField lineId = new JTextField(), stationId = new JTextField(), position = new JTextField();
        if (!Dialogs.form(this, "reorder line stations", "line's Id:", lineId, "station's Id:", stationId,
                "new position (1 = first):", position)) return;

        MetroLine line = MetroLine.findLineById(FileManager.lines, lineId.getText().trim());
        if (line == null) { Dialogs.error(this, "line Id not found"); return; }

        int pos;
        try {
            pos = Integer.parseInt(position.getText().trim());
        } catch (NumberFormatException ex) {
            pos = 0;
        }

        String sId = stationId.getText().trim();
        ArrayList<Station> stations = line.getStations();
        int old = -1;
        for (int i = 0; i < stations.size(); i++) {
            if (stations.get(i).getStationId().equalsIgnoreCase(sId)) old = i;
        }

        if (old == -1 || pos < 1 || pos > stations.size()) {
            Dialogs.error(this, "invalid station or position");
            return;
        }

        stations.add(pos - 1, stations.remove(old));
        FileManager.saveLines();
    }

    private void listLines() {
        FileManager.loadLines();

        JPanel listLinesPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        listLinesPanel.add(new JLabel("Id  ,  Line name   ,   Stations"));

        for (MetroLine u : FileManager.lines) {
            String stations = u.getStations().stream()
                    .map(Station::getStationId).collect(Collectors.joining(" > "));
            listLinesPanel.add(new JLabel(u.getLineId() + "  ,  " + u.getLineName() + "  ,  " + stations));
        }

        JOptionPane.showMessageDialog(this, listLinesPanel, "list lines", JOptionPane.PLAIN_MESSAGE);
    }
}
