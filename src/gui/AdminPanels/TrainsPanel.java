package gui.AdminPanels;
import javax.swing.*;
import java.awt.*;


import gui.Dialogs;
import javax.swing.*;
import models.Train;
import utils.FileManager;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class TrainsPanel extends JPanel{
    //Colors:-
private final Color HEADER_COLOR = Color.decode("#702D45");
private final Color SIDEBAR_COLOR = Color.decode("#243D63");

private final Color PRIMARY_BUTTON_COLOR = Color.decode("#243D63");
private final Color SECONDARY_BUTTON_COLOR = Color.decode("#E99542");

private final Color BACKGROUND_COLOR = Color.decode("#F2EEE8");
private final Color PANEL_COLOR = Color.decode("#FFFFFF");

private final Color PRIMARY_TEXT_COLOR = Color.decode("#34343B");
private final Color SECONDARY_TEXT_COLOR = Color.decode("#777777");


private JTextField idfield;
private JTextField capacityfield;
private JComboBox statusBox;
private JTable trainTable;
private DefaultTableModel tableModel;
    public TrainsPanel (){
        setLayout(new BorderLayout());
        setBackground(BACKGROUND_COLOR);
        setLayout(new BorderLayout());
       
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(new Color(112,45,69));
        JLabel title = new JLabel("Train Management");
        title.setFont(new Font("Arial",Font.BOLD,26));
        title.setForeground(Color.WHITE);
        
        header.add(title);
        add(header , BorderLayout.NORTH);
        
        JPanel form = new JPanel();
        form.setBackground(Color.white);
        
        JLabel id= new JLabel("Train ID");
        idfield = new JTextField();
        
        JLabel capacity = new JLabel("Capacity");
        capacityfield = new JTextField();
        
        JLabel status = new JLabel (" Service Status");
        statusBox = new JComboBox<>(new String[]{"Active","Maintenance"});
        
        JButton addButton = new JButton ("Add Train");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        addButton.setBackground(PRIMARY_BUTTON_COLOR);
        addButton.setForeground(Color.white);
        updateButton.setBackground(SECONDARY_BUTTON_COLOR);
        deleteButton.setBackground(SECONDARY_BUTTON_COLOR);
        
        Font labelFont = new Font ("Arial" , Font.BOLD , 18);
        Font fieldFont = new Font ("Arial" , Font.PLAIN , 15);
        id.setFont(labelFont);
        capacity.setFont(labelFont);
        status.setFont(labelFont);
        idfield.setFont(fieldFont);
        capacityfield.setFont(fieldFont);
        
        
        form.setLayout(null);
        id.setBounds(20, 20, 100, 30);
        idfield.setBounds(130, 20, 180, 30);
        capacity.setBounds(20, 70, 100, 30);
        capacityfield.setBounds(130, 70, 180, 30);
        status.setBounds(20, 120, 150, 30);
        statusBox.setBounds(180, 120, 180, 30);
        addButton.setBounds(80, 160, 100, 35);
        updateButton.setBounds(200, 160, 100, 35);
        deleteButton.setBounds(320,160,100,35);
        
        //TABLE:-
        String[] columns = {"Train ID","Capacity","Service Status"};
        tableModel = new DefaultTableModel(columns , 0);
        trainTable = new JTable(tableModel);
        trainTable.getSelectionModel().addListSelectionListener(e->{
            if(!e.getValueIsAdjusting()){
                int selectedRow = trainTable.getSelectedRow();
                if(selectedRow!=-1){
                    idfield.setText(tableModel.getValueAt(selectedRow, 0).toString());
                    capacityfield.setText(tableModel.getValueAt(selectedRow , 1).toString());
                    statusBox.setSelectedItem(tableModel.getValueAt(selectedRow,2).toString());
                }
            }
        });
        JScrollPane scrollPane = new JScrollPane(trainTable);
        add(scrollPane,BorderLayout.SOUTH);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0,0,0,0));
        //CALL:-
        TrainTable();
        
       
        
        form.add(id);
        form.add(idfield);
        form.add(capacity);
        form.add(capacityfield);
        form.add(status);
        form.add(statusBox);
        form.add(addButton);
        form.add(updateButton);
        form.add(deleteButton);
        
        add(form,BorderLayout.CENTER);
        addButton.addActionListener(e->recordTrain());
        updateButton.addActionListener(e->updateTrain());
        deleteButton.addActionListener(e->deleteTrain());
    }
    
    private void recordTrain(){
        String id =idfield.getText().trim();
        String capacityText = capacityfield.getText().trim();
        String status = statusBox.getSelectedItem().toString();
        
        //Check Empty Fields:-
        if(id.isEmpty()||capacityText.isEmpty()){
            JOptionPane.showMessageDialog(this,"Please Fill all fields!");
            return;
        }
        
        try{
            int capacity = Integer.parseInt(capacityText);
            //check capacity:-
            if(capacity<=0){
                JOptionPane.showMessageDialog(this,"Cabacity must be Greater than zero!");
                return;
            }
            //check duplicate id:-
            if(Train.findTrainById(FileManager.trains, id)!= null){
                JOptionPane.showMessageDialog(this,"Train ID already exist!");
                return;
            }
            //create new train:-
            Train train = new Train(id,capacity,status);
            //add train to list:-
            FileManager.trains.add(train);
            //sace data:-
            FileManager.saveTrain();
            JOptionPane.showMessageDialog(this,"Train added successfully!");
            //update the Table:-
            TrainTable();
            //clear fields:-
            idfield.setText("");
            capacityfield.setText("");
            statusBox.setSelectedIndex(0);
        }
        catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this,"Capacity Must ba a valid number!");
        } 
    }
    
    private void updateTrain(){
        String id = idfield.getText().trim();
        String capacityText = capacityfield.getText().trim();
        String status = statusBox.getSelectedItem().toString();
        
        //check empty fields:-
        if(id.isEmpty()||capacityText.isEmpty()){
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }
        try{
            int capacity = Integer.parseInt(capacityText);
            //check capacity:-
            if(capacity<=0){
                JOptionPane.showMessageDialog(this,"Capacity must be greater than zero!");
                return;
            }
            //search the train:-
            Train train = Train.findTrainById(FileManager.trains , id);
            if(train==null){
                JOptionPane.showMessageDialog(this,"Train does not exist!");
                return;
            }
            //update the train details:-
            train.updateTrainDetails(capacity, status);
            //save data:-
            FileManager.saveTrain();
            JOptionPane.showMessageDialog(this, "Train Updated successfully!");
            //update the Table:-
            TrainTable();
            //clear fields:-
            idfield.setText("");
            capacityfield.setText("");
            statusBox.setSelectedIndex(0);
        }
        catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this, "Capacity must be a valid nimber!");
        }
        }
    private void deleteTrain(){
        String id = idfield.getText().trim();
        //check empty id:-
        if(id.isEmpty()){
            JOptionPane.showMessageDialog(this,"Please Enter the ID!");
            return;
        }
        //search train:-
        Train train = Train.findTrainById(FileManager.trains , id);
        if(train==null){
            JOptionPane.showMessageDialog(this, "Train does not exist!");
            return;
        }
        //make sure:-
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this train?","confirm Delete",JOptionPane.YES_NO_OPTION);
        if(choice==JOptionPane.YES_NO_OPTION){
            FileManager.trains.remove(train);
            FileManager.saveTrain();
            JOptionPane.showMessageDialog(this,"Train Deleted successfully!");
            //update the Table:-
            TrainTable();
            //set fields:-
            idfield.setText("");
            capacityfield.setText("");
            statusBox.setSelectedIndex(0);
        }
    }
    private void TrainTable(){
        tableModel.setRowCount(0);
        for(Train train :FileManager.trains){
            Object[]row = {
                train.getTrainId(),
                train.getCapacity(),
                train.getServiceStatus()
            };
            tableModel.addRow(row);
        }
    }
    
}
