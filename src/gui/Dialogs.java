package gui;

import java.awt.Component;
import java.awt.GridLayout;
import javax.swing.*;

// Small dialogs that every panel uses, written once.
public final class Dialogs {
    private Dialogs() {
    }

    // Strings become labels; other components are added as they are.
    public static boolean form(Component parent, String title, Object... parts) {
        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));
        for (Object part : parts) {
            panel.add(part instanceof String ? new JLabel((String) part) : (JComponent) part);
        }
        return JOptionPane.showConfirmDialog(parent, panel, title, JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION;
    }

    public static void error(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
