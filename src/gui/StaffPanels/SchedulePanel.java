package gui.StaffPanels;

import gui.Dialogs;
import javax.swing.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import models.MetroLine;
import models.Train;
import models.TripSchedule;
import utils.FileManager;

public class SchedulePanel extends JPanel {
    JButton createScheduleButton = new JButton("Create train schedule");
    JButton updateScheduleButton = new JButton("Update/cancel schedule");

    public SchedulePanel() {
        add(createScheduleButton);
        add(updateScheduleButton);

        createScheduleButton.addActionListener(e -> createSchedule());
        updateScheduleButton.addActionListener(e -> updateOrCancelSchedule());
    }

    private LocalDateTime parseTime(String text) {
        try {
            return LocalDateTime.parse(text);
        } catch (DateTimeParseException ex) {
            return null;
        }
    }

    private void createSchedule() {
        FileManager.loadSchedules();
        FileManager.loadTrain();
        FileManager.loadLines();

        JTextField Id = new JTextField(), trainId = new JTextField(), lineId = new JTextField();
        JTextField departure = new JTextField(), arrival = new JTextField();
        if (!Dialogs.form(this, "create schedule", "schedule's Id:", Id, "train's Id:", trainId,
                "line's Id:", lineId, "departure (yyyy-MM-ddTHH:mm):", departure,
                "arrival (yyyy-MM-ddTHH:mm):", arrival)) return;

        String newId = Id.getText().trim(), newTrain = trainId.getText().trim();
        String newLine = lineId.getText().trim();
        LocalDateTime newDeparture = parseTime(departure.getText().trim());
        LocalDateTime newArrival = parseTime(arrival.getText().trim());

        if (newId.isEmpty() || newTrain.isEmpty() || newLine.isEmpty()
                || departure.getText().trim().isEmpty() || arrival.getText().trim().isEmpty()) {
            Dialogs.error(this, "all fields must be filled");
        } else if (newDeparture == null || newArrival == null) {
            Dialogs.error(this, "time must be like 2026-12-11T08:30");
        } else if (!newArrival.isAfter(newDeparture)) {
            Dialogs.error(this, "arrival must be after departure");
        } else if (null != TripSchedule.findTripById(FileManager.schedules, newId)) {
            Dialogs.error(this, "Id already exists");
        } else if (null == Train.findTrainById(FileManager.trains, newTrain)) {
            Dialogs.error(this, "train Id not found");
        } else if (null == MetroLine.findLineById(FileManager.lines, newLine)) {
            Dialogs.error(this, "line Id not found");
        } else {
            FileManager.schedules.add(new TripSchedule(newId, newTrain, newLine,
                    newDeparture, newArrival, "Scheduled"));
            FileManager.saveSchedules();
        }
    }

    private void updateOrCancelSchedule() {
        FileManager.loadSchedules();

        JTextField Id = new JTextField();
        if (!Dialogs.form(this, "update/cancel schedule", "The ID of the schedule:", Id)) return;

        TripSchedule schedule = TripSchedule.findTripById(FileManager.schedules, Id.getText().trim());
        if (schedule == null) { Dialogs.error(this, "Id not found"); return; }

        String[] options = {"Update time", "Cancel schedule"};
        int choice = JOptionPane.showOptionDialog(this, schedule.toFileString(), "schedule",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

        if (choice == 1) {
            schedule.cancelTrip();
        } else if (choice == 0) {
            JTextField departure = new JTextField(schedule.getDepartureTime().toString());
            JTextField arrival = new JTextField(schedule.getArrivalTime().toString());
            if (!Dialogs.form(this, "new schedule info", "Enter new departure time:", departure,
                    "Enter new arrival time:", arrival)) return;

            LocalDateTime newDeparture = parseTime(departure.getText().trim());
            LocalDateTime newArrival = parseTime(arrival.getText().trim());
            if (newDeparture == null || newArrival == null) { Dialogs.error(this, "time must be like 2026-12-11T08:30"); return; }
            if (!newArrival.isAfter(newDeparture)) { Dialogs.error(this, "arrival must be after departure"); return; }

            schedule.updateSchedule(newDeparture, newArrival, "Scheduled");
        } else {
            return;
        }

        FileManager.saveSchedules();
    }
}
