package gui.StaffPanels;

import javax.swing.JButton;
import javax.swing.JPanel;

public class SchedulePanel extends JPanel{
    JButton createScheduleButton = new JButton("Create train schedule");
    JButton updateScheduleButton = new JButton("Update/cancel schedule");
    
    public SchedulePanel(){
        this.add(createScheduleButton);
        this.add(updateScheduleButton);
    }
}
