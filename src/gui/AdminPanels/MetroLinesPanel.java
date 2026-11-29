package gui.AdminPanels;

import javax.swing.JButton;
import javax.swing.JPanel;

public class MetroLinesPanel extends JPanel {
    JButton createLineButton = new JButton("Add line");
    JButton updateLineButton = new JButton("Update line");
    JButton addStationToLineButton = new JButton("Add station to line");
    JButton addRemoveStationfromLineButton = new JButton("Remove station from line");
    JButton listLineButton = new JButton("List line");
    JButton reorderLineStationsButton = new JButton("Update line");
    
    public MetroLinesPanel(){
        this.add(createLineButton);
        this.add(updateLineButton);
        this.add(addStationToLineButton);
        this.add(addRemoveStationfromLineButton);
        this.add(reorderLineStationsButton);
        this.add(listLineButton);
    }
}
