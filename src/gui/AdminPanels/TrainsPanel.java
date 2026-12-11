package gui.AdminPanels;

import gui.Dialogs;
import javax.swing.*;
import models.Train;
import utils.FileManager;

public class TrainsPanel extends JPanel {
    JButton recordTrainsButton = new JButton("Record a train");
    JButton updateTrainsButton = new JButton("Update a train");

    public TrainsPanel() {
        add(recordTrainsButton);
        add(updateTrainsButton);

        recordTrainsButton.addActionListener(e -> recordTrain());
        updateTrainsButton.addActionListener(e -> updateTrain());
    }

    private int indexOfTrain(String trainId) {
        for (int i = 0; i < FileManager.trains.size(); i++) {
            if (FileManager.trains.get(i).getTrainId().contentEquals(trainId)) {
                return i;
            }
        }
        return -1;
    }

    private void recordTrain() {
        FileManager.loadTrain();

        JTextField Id = new JTextField(), capacity = new JTextField(), serviceStatus = new JTextField();
        if (!Dialogs.form(this, "record train", "train's Id:", Id, "train's capacity:", capacity,
                "train's service status:", serviceStatus)) {
            FileManager.saveTrain();
            return;
        }

        String newId = Id.getText().trim(), newCapacity = capacity.getText().trim();
        String newServiceStatus = serviceStatus.getText().trim();
        if (newCapacity.isEmpty() || newId.isEmpty() || newServiceStatus.isEmpty()) {
            Dialogs.error(this, "all fields must be filled");
            return;
        }

        FileManager.trains.add(new Train(newId, Integer.parseInt(newCapacity), newServiceStatus));
        FileManager.saveTrain();
    }

    private void updateTrain() {
        FileManager.loadTrain();

        JTextField Id = new JTextField();
        if (!Dialogs.form(this, "update train", "The ID of the train you want to update:", Id)) return;

        String inputId = Id.getText().trim();
        if (inputId.isEmpty()) {
            Dialogs.error(this, "an Id must be entered");
            return;
        }
        if (null == Train.findTrainById(FileManager.trains, inputId)) {
            Dialogs.error(this, "Id not found");
            return;
        }

        int pos = indexOfTrain(inputId);
        if (pos < 0) {
            FileManager.saveTrain();
            return;
        }

        Train train = FileManager.trains.get(pos);
        JTextField capacity = new JTextField(Integer.toString(train.getCapacity()));
        JTextField serviceStatus = new JTextField(train.getServiceStatus());
        if (!Dialogs.form(this, "new train info", "Enter new capacity:", capacity,
                "Enter new service status:", serviceStatus)) {
            FileManager.saveTrain();
            return;
        }

        String newCapacity = capacity.getText().trim();
        String newServiceStatus = serviceStatus.getText().trim();
        if (newCapacity.isEmpty() || newServiceStatus.isEmpty()) {
            Dialogs.error(this, "one or more fields are empty");
            return;
        }

        FileManager.trains.set(pos, new Train(inputId, Integer.parseInt(newCapacity), newServiceStatus));
        FileManager.saveTrain();
    }
}
