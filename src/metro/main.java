package metro;

import gui.LoginFrame;
import javax.swing.SwingUtilities;
import utils.FileManager;

public class main {
    public static void main(String[] args) {
        FileManager.loadAll();
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}