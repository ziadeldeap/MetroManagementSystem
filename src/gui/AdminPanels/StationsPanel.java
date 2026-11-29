package gui.AdminPanels;

import javax.swing.*;
import java.awt.*;
import models.Station;
import utils.FileManager;

public class StationsPanel extends JPanel{
    private final JButton createStationButton = new JButton("Add station");
    private final JButton updateStationButton = new JButton("Update station");
    private final JButton deleteStationButton = new JButton("Delete station");
    private final JButton listAllStationsButton = new JButton("List stations");
    private final JButton searchStationButton = new JButton("Search for station");
    
    public StationsPanel(){
        this.add(createStationButton);
        this.add(updateStationButton);
        this.add(deleteStationButton);
        this.add(listAllStationsButton);
        this.add(searchStationButton);
        
        createStationButton.addActionListener(e -> addStation());
        updateStationButton.addActionListener(e -> updateStation());
        deleteStationButton.addActionListener(e -> deleteStation());
        listAllStationsButton.addActionListener(e -> listStations());
        searchStationButton.addActionListener(e -> searchStation());
    }
    
    private void addStation(){
        FileManager.loadStations();

        JTextField Id = new JTextField();
        JTextField name = new JTextField();
        JTextField location = new JTextField();

        JPanel addStationPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        addStationPanel.add(new JLabel("station's Id:"));
        addStationPanel.add(Id);
        addStationPanel.add(new JLabel("station's name:"));
        addStationPanel.add(name);
        addStationPanel.add(new JLabel("station's location:"));
        addStationPanel.add(location);

        int result = JOptionPane.showConfirmDialog(this, addStationPanel, 
                "add station",JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            String newId = Id.getText().trim();
            String newName = name.getText().trim();
            String newLocation = location.getText().trim();

            if (newName.isEmpty() || newId.isEmpty() || newLocation.isEmpty()) {
                JOptionPane.showMessageDialog(this, "all fields must be filled", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Station station = new Station(newId, newName, newLocation);
            FileManager.stations.add(station);

            FileManager.saveStations();
        }
    }
    
    
    private void updateStation() {
        FileManager.loadStations();

        JTextField Id = new JTextField();
        JTextField name = new JTextField();
        JTextField location = new JTextField();

        JPanel updateStationPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        updateStationPanel.add(new JLabel("The ID of the station you want to update:"));
        updateStationPanel.add(Id);
        
        int result = JOptionPane.showConfirmDialog(this, updateStationPanel, 
            "update station",JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION){
            String inputId = Id.getText().trim();
            
            if (inputId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "an Id must be entered", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if(null == Station.findStationById(FileManager.stations, inputId)){
                JOptionPane.showMessageDialog(this, "Id not found", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int pos = 0;
            for(Station u : FileManager.stations){
                if(u.getStationId().contentEquals(inputId)){
                    
                    updateStationPanel = new JPanel(new GridLayout(0, 1, 5, 5));
                    updateStationPanel.add(new JLabel("Enter new name:"));
                    updateStationPanel.add(name);
                    updateStationPanel.add(new JLabel("Enter new location:"));
                    updateStationPanel.add(location);
                    
                    name.setText(u.getName());
                    location.setText(u.getLocation());
                    
                    result = JOptionPane.showConfirmDialog(this, updateStationPanel, 
                            "new station info",JOptionPane.OK_CANCEL_OPTION);
                    
                    if (result == JOptionPane.OK_OPTION) {
            
                        String newName = name.getText().trim();
                        String newLocation = location.getText().trim();

                        if (newName.isEmpty() || newLocation.isEmpty()) {
                            JOptionPane.showMessageDialog(this, "one or more fields are empty", "Error", 
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        Station station = new Station(inputId, newName, newLocation);
                        FileManager.stations.set(pos,station);
                        break;
                    }
                }
                pos++;
            }
            FileManager.saveStations();
        }
    }
    
    private void deleteStation(){
        FileManager.loadStations();

        JTextField Id = new JTextField();

        JPanel addTrainPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        addTrainPanel.add(new JLabel("The ID of the station you want to delete:"));
        addTrainPanel.add(Id);
        
        int result = JOptionPane.showConfirmDialog(this, addTrainPanel, 
            "delete station",JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION){
            String inputId = Id.getText().trim();
            
            if (inputId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "an Id must be entered", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if(null == Station.findStationById(FileManager.stations, inputId)){
                JOptionPane.showMessageDialog(this, "Id not found", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int pos = 0;
            for(Station u : FileManager.stations){
                if(u.getStationId().contentEquals(inputId)){
                    FileManager.stations.remove(pos);
                    break;
                }
                pos++;
            }
            FileManager.saveStations();
        }
    }
    
    private void listStations(){
        FileManager.loadStations();

        JPanel listStationsPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        listStationsPanel.add(new JLabel("Id  ,  Station name   ,   Location"));

        for (Station u : FileManager.stations){
            listStationsPanel.add(new JLabel(u.toFileString()));
        }

        JOptionPane.showMessageDialog(this, listStationsPanel, "list stations",JOptionPane.PLAIN_MESSAGE);
    }
    
    private void searchStation(){
       FileManager.loadStations();

        JTextField Id = new JTextField();

        JPanel searchStationPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        searchStationPanel.add(new JLabel("The ID of the station you want:"));
        searchStationPanel.add(Id);
        
        int result = JOptionPane.showConfirmDialog(this, searchStationPanel, 
                "search for station",JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION){
            String inputId = Id.getText().trim();
            
            if (inputId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "an Id must be entered", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if(null == Station.findStationById(FileManager.stations, inputId)){
                JOptionPane.showMessageDialog(this, "Id not found", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int pos = 0;
            for(Station u : FileManager.stations){
                if(u.getStationId().contentEquals(inputId)){
                    searchStationPanel = new JPanel(new GridLayout(0, 1, 5, 5));
                    searchStationPanel.add(new JLabel(u.toFileString()));
                    
                    JOptionPane.showMessageDialog(this, searchStationPanel, 
                            "station info",JOptionPane.INFORMATION_MESSAGE);
                    break;
                }
                pos++;
            }
        }
    }
}
