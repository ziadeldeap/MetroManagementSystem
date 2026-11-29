package gui.StaffPanels;

import javax.swing.JButton;
import javax.swing.JPanel;

public class TicketPanel extends JPanel{
    JButton recordTicketButton = new JButton("Record ticket");
    JButton cancelTicketButton = new JButton("Cancel ticket");
    
    public TicketPanel(){
        this.add(recordTicketButton);
        this.add(cancelTicketButton);
    }
}
