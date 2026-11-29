package gui.AdminPanels;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import models.Train;
import utils.FileManager;

public class TrainsPanel extends JPanel{
    
    JButton recordTrainsButton = new JButton("Record a train");
    JButton updateTrainsButton = new JButton("Update a train");
    
    public TrainsPanel(){
        this.add(recordTrainsButton);
        this.add(updateTrainsButton);
        
        recordTrainsButton.addActionListener(e -> recordTrain());
        updateTrainsButton.addActionListener(e -> updateTrain());
    }
    
    private void recordTrain(){
        FileManager.loadTrain();

        JTextField Id = new JTextField();
        JTextField capacity = new JTextField();
        JTextField serviceStatus = new JTextField();

        JPanel recordTrainPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        recordTrainPanel.add(new JLabel("train's Id:"));
        recordTrainPanel.add(Id);
        recordTrainPanel.add(new JLabel("train's capacity:"));
        recordTrainPanel.add(capacity);
        recordTrainPanel.add(new JLabel("train's service status:"));
        recordTrainPanel.add(serviceStatus);

        int result = JOptionPane.showConfirmDialog(this, recordTrainPanel, 
                "record train",JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            String newId = Id.getText().trim();
            String newCapacity = capacity.getText().trim();
            String newServiceStatus = serviceStatus.getText().trim();

            if (newCapacity.isEmpty() || newId.isEmpty() || newServiceStatus.isEmpty()) {
                JOptionPane.showMessageDialog(this, "all fields must be filled", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Train train = new Train(newId, Integer.parseInt(newCapacity), newServiceStatus);
            FileManager.trains.add(train);
        }
        
        FileManager.saveTrain();
    }
    private void updateTrain(){
        FileManager.loadTrain();

        JTextField Id = new JTextField();
        JTextField capacity = new JTextField();
        JTextField serviceStatus = new JTextField();

        JPanel updateTrainPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        updateTrainPanel.add(new JLabel("The ID of the train you want to update:"));
        updateTrainPanel.add(Id);
        
        int result = JOptionPane.showConfirmDialog(this, updateTrainPanel, 
            "update train",JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION){
            String inputId = Id.getText().trim();
            
            if (inputId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "an Id must be entered", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if(null == Train.findTrainById(FileManager.trains, inputId)){
                JOptionPane.showMessageDialog(this, "Id not found", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int pos = 0;
            for(Train u : FileManager.trains){
                if(u.getTrainId().contentEquals(inputId)){
                    
                    updateTrainPanel = new JPanel(new GridLayout(0, 1, 5, 5));
                    updateTrainPanel.add(new JLabel("Enter new capacity:"));
                    updateTrainPanel.add(capacity);
                    updateTrainPanel.add(new JLabel("Enter new service status:"));
                    updateTrainPanel.add(serviceStatus);
                    
                    capacity.setText(Integer.toString(u.getCapacity()));
                    serviceStatus.setText(u.getServiceStatus());
                    
                    result = JOptionPane.showConfirmDialog(this, updateTrainPanel, 
                            "new train info",JOptionPane.OK_CANCEL_OPTION);
                    
                    if (result == JOptionPane.OK_OPTION) {
            
                        String newCapacity = capacity.getText().trim();
                        String newserviceStatus = serviceStatus.getText().trim();

                        if (newCapacity.isEmpty() || newserviceStatus.isEmpty()) {
                            JOptionPane.showMessageDialog(this, "one or more fields are empty", "Error", 
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        Train train = new Train(inputId, Integer.parseInt(newCapacity), newserviceStatus);
                        FileManager.trains.set(pos,train);
                        break;
                    }
                }
                pos++;
            }
            FileManager.saveTrain();
        }
    }
}
