package metro;

import gui.LoginFrame;
import utils.FileManager;

public class main {
    public static void main(String[] args) {
        FileManager.loadAll();
        FileManager.saveAll();

        new LoginFrame();
    }
}
