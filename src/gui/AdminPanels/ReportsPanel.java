package gui.AdminPanels;

import javax.swing.JButton;
import javax.swing.JPanel;

public class ReportsPanel extends JPanel {
    JButton tripReportsButton = new JButton("Trip report");
    JButton ticketReportsButton = new JButton("Tickets report");
    JButton revenueReportsButton = new JButton("Revenue report");
    
    public ReportsPanel(){
        this.add(tripReportsButton);
        this.add(ticketReportsButton);
        this.add(revenueReportsButton);
    }
}
