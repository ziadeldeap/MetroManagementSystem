/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metro;


import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import gui.AdminPanels.StationsPanel;

/**
 *
 * @author gigabyte
 */
public class testStations {
     public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Metro Management System");

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            frame.setSize(1100, 750);

            frame.setLocationRelativeTo(null);

            frame.setContentPane(new StationsPanel());

            frame.setVisible(true);

        });
    }
}
