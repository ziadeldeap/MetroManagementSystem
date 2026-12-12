
package gui.AdminPanels;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

import models.MetroLine;
import models.Station;
import utils.FileManager;

public class MetroLinesPanel extends JPanel {

    private final Color HEADER = Color.decode("#702D45");
    private final Color BLUE = Color.decode("#243D63");
    private final Color ORANGE = Color.decode("#E99542");
    private final Color BG = Color.decode("#F2EEE8");
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = Color.decode("#34343B");

    private JTextField idField, nameField;
    private JTable table;
    private DefaultTableModel model;

    public MetroLinesPanel() {
        setLayout(new BorderLayout(0, 20));
        setBackground(BG);
        setBorder(new EmptyBorder(20, 25, 20, 25));

        FileManager.loadStations();
        FileManager.loadLines();

        createHeader();
        createContent();
        refreshTable();
    }

    // HEADER
    private void createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("Metro Lines Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel("Manage metro lines and stations");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(230, 220, 220));

        JPanel labels = new JPanel();
        labels.setLayout(new BoxLayout(labels, BoxLayout.Y_AXIS));
        labels.setBackground(HEADER);
        labels.add(title);
        labels.add(Box.createVerticalStrut(5));
        labels.add(subtitle);

        header.add(labels, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);
    }

    // MAIN CONTENT
    private void createContent() {
        JPanel content = new JPanel(new BorderLayout(0, 20));
        content.setBackground(BG);

        JPanel form = new JPanel(new BorderLayout(0, 15));
        form.setBackground(WHITE);
        form.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("Line Information");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setForeground(TEXT);

        JPanel fields = new JPanel(new GridLayout(1, 2, 15, 10));
        fields.setBackground(WHITE);

        idField = new JTextField();
        nameField = new JTextField();

        fields.add(inputGroup("Line ID", idField));
        fields.add(inputGroup("Line Name", nameField));

        JPanel buttons = new JPanel(new GridLayout(4, 3, 10, 10));
        buttons.setBackground(WHITE);

        addButton(buttons, "Add Line", BLUE, this::addLine);
        addButton(buttons, "Update Line", ORANGE, this::updateLine);
        addButton(buttons, "Add Station to Line", BLUE,
                () -> addRemoveStation(true));
        addButton(buttons, "Remove Station from Line", HEADER,
                () -> addRemoveStation(false));
        addButton(buttons, "Reorder Stations", ORANGE,
                this::reorderStations);
        addButton(buttons, "List Lines", BLUE, this::listLines);

        addButton(buttons, "Add Branch", BLUE, this::addBranch);
        addButton(buttons, "Remove Branch", HEADER, this::removeBranch);
        addButton(buttons, "Add Station to Branch", BLUE,
                () -> branchStation(true));
        addButton(buttons, "Remove Station from Branch", HEADER,
                () -> branchStation(false));
        addButton(buttons, "Reorder Branch Stations", ORANGE,
                this::reorderBranch);

        JPanel center = new JPanel(new BorderLayout(0, 15));
        center.setBackground(WHITE);
        center.add(fields, BorderLayout.NORTH);
        center.add(buttons, BorderLayout.CENTER);

        form.add(heading, BorderLayout.NORTH);
        form.add(center, BorderLayout.CENTER);

        content.add(form, BorderLayout.NORTH);
        content.add(createTablePanel(), BorderLayout.CENTER);

        add(content, BorderLayout.CENTER);
    }

    // INPUT FIELD
    private JPanel inputGroup(String title, JTextField field) {
        JPanel panel = new JPanel(new BorderLayout(0, 7));
        panel.setBackground(WHITE);

        JLabel label = new JLabel(title);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(Color.decode("#777777"));

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(150, 35));
        field.setBackground(BG);
        field.setForeground(TEXT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215, 210, 205)),
                new EmptyBorder(5, 10, 5, 10)));

        panel.add(label, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }

    // BUTTON
    private void addButton(JPanel panel, String title,
                           Color color, Runnable action) {
        JButton button = new JButton(title);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> action.run());
        panel.add(button);
    }

    // TABLE
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(WHITE);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("All Metro Lines");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT);

        model = new DefaultTableModel(
                new String[]{"Line ID", "Line Name", "Stations and Branches"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(35);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setShowGrid(false);
        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(BLUE);
        table.getTableHeader().setForeground(WHITE);
        table.setSelectionBackground(new Color(230, 220, 220));
        table.setSelectionForeground(TEXT);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                idField.setText(model.getValueAt(row, 0).toString());
                nameField.setText(model.getValueAt(row, 1).toString());
            }
        });

        panel.add(title, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    // REFRESH TABLE
    private void refreshTable() {
        model.setRowCount(0);

        for (MetroLine line : FileManager.lines) {
            String details = "Main: " + stationNames(line.getStations());

            for (int i = 0; i < line.getBranches().size(); i++) {
                details += " | Branch " + (i + 1) + ": "
                        + stationNames(line.getBranches().get(i));
            }

            model.addRow(new Object[]{
                line.getLineId(), line.getLineName(), details
            });
        }
    }

    // GET STATION NAMES
    private String stationNames(ArrayList<Station> stations) {
        StringBuilder result = new StringBuilder();

        for (Station s : stations) {
            if (result.length() > 0) result.append(", ");
            result.append(s.getName());
        }

        return result.toString();
    }

    // FIND LINE
    private MetroLine getSelectedLine() {
        return MetroLine.findLineById(
                FileManager.lines, idField.getText().trim());
    }

    // CHOOSE LINE
    private MetroLine chooseLine() {
        if (FileManager.lines.isEmpty()) {
            showMessage("No metro lines available!");
            return null;
        }

        Object selected = JOptionPane.showInputDialog(
                this, "Select a metro line:", "Choose Line",
                JOptionPane.QUESTION_MESSAGE, null,
                FileManager.lines.toArray(), FileManager.lines.get(0));

        return (MetroLine) selected;
    }

    // CHOOSE STATION
    private Station chooseStation(ArrayList<Station> stations) {
        if (stations.isEmpty()) {
            showMessage("No stations available!");
            return null;
        }

        String[] options = new String[stations.size()];

        for (int i = 0; i < stations.size(); i++) {
            Station s = stations.get(i);
            options[i] = s.getStationId() + " - " + s.getName();
        }

        Object selected = JOptionPane.showInputDialog(
                this, "Select a station:", "Choose Station",
                JOptionPane.QUESTION_MESSAGE, null,
                options, options[0]);

        if (selected == null) return null;

        for (int i = 0; i < options.length; i++) {
            if (options[i].equals(selected)) return stations.get(i);
        }

        return null;
    }

    // CHOOSE BRANCH
    private int chooseBranch(MetroLine line) {
        if (line.getBranches().isEmpty()) {
            showMessage("No branches available!");
            return -1;
        }

        String[] options = new String[line.getBranches().size()];

        for (int i = 0; i < options.length; i++)
            options[i] = "Branch " + (i + 1);

        String selected = (String) JOptionPane.showInputDialog(
                this, "Select a branch:", "Choose Branch",
                JOptionPane.QUESTION_MESSAGE, null,
                options, options[0]);

        return selected == null ? -1
                : Integer.parseInt(selected.replace("Branch ", "")) - 1;
    }

    // ADD LINE
    private void addLine() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();

        if (id.isEmpty() || name.isEmpty()) {
            showMessage("Please fill in all fields!");
            return;
        }

        if (MetroLine.findLineById(FileManager.lines, id) != null) {
            showMessage("Line ID already exists!");
            return;
        }

        FileManager.lines.add(new MetroLine(id, name));
        saveChanges();
        clearFields();
        showMessage("Line added successfully!");
    }

    // UPDATE LINE
    private void updateLine() {
        MetroLine line = getSelectedLine();
        String name = nameField.getText().trim();

        if (line == null || name.isEmpty()) {
            showMessage("Select a line and enter its name!");
            return;
        }

        line.setLineName(name);
        saveChanges();
        clearFields();
        showMessage("Line updated successfully!");
    }

    // ADD OR REMOVE STATION FROM MAIN ROUTE
    private void addRemoveStation(boolean add) {
        MetroLine line = chooseLine();
        if (line == null) return;

        ArrayList<Station> available = add
                ? FileManager.stations : line.getStations();

        Station station = chooseStation(available);
        if (station == null) return;

        boolean success = add
                ? line.addStation(station)
                : line.removeStation(station.getStationId());

        if (!success) {
            showMessage(add ? "Station already exists in this line!"
                    : "Could not remove station!");
            return;
        }

        saveChanges();
        showMessage(add ? "Station added successfully!"
                : "Station removed successfully!");
    }

    // REORDER MAIN STATIONS
    private void reorderStations() {
        MetroLine line = chooseLine();
        if (line == null) return;

        ArrayList<Station> stations = line.getStations();
        Station station = chooseStation(stations);
        if (station == null) return;

        String input = JOptionPane.showInputDialog(
                this, "Enter new position (1 - " + stations.size() + "):");

        if (input == null) return;

        try {
            int position = Integer.parseInt(input);

            if (position < 1 || position > stations.size()) {
                showMessage("Invalid position!");
                return;
            }

            stations.remove(station);
            stations.add(position - 1, station);

            saveChanges();
            showMessage("Stations reordered successfully!");

        } catch (NumberFormatException e) {
            showMessage("Please enter a valid number!");
        }
    }

    // ADD BRANCH
    private void addBranch() {
        MetroLine line = chooseLine();
        if (line == null) return;

        String[] names = new String[FileManager.stations.size()];

        for (int i = 0; i < names.length; i++) {
            Station s = FileManager.stations.get(i);
            names[i] = s.getStationId() + " - " + s.getName();
        }

        JList<String> list = new JList<>(names);
        list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        int result = JOptionPane.showConfirmDialog(
                this, new JScrollPane(list), "Select Branch Stations",
                JOptionPane.OK_CANCEL_OPTION);

        if (result != JOptionPane.OK_OPTION) return;

        ArrayList<Station> branch = new ArrayList<>();

        for (int i : list.getSelectedIndices())
            branch.add(FileManager.stations.get(i));

        if (!line.addBranch(branch)) {
            showMessage("Invalid or empty branch!");
            return;
        }

        saveChanges();
        showMessage("Branch added successfully!");
    }

    // REMOVE BRANCH
    private void removeBranch() {
        MetroLine line = chooseLine();
        if (line == null) return;

        int index = chooseBranch(line);
        if (index == -1) return;

        int confirm = JOptionPane.showConfirmDialog(
                this, "Are you sure you want to remove this branch?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) return;

        line.removeBranch(index);
        saveChanges();
        showMessage("Branch removed successfully!");
    }

    // ADD OR REMOVE STATION FROM BRANCH
    private void branchStation(boolean add) {
        MetroLine line = chooseLine();
        if (line == null) return;

        int branch = chooseBranch(line);
        if (branch == -1) return;

        ArrayList<Station> stations = add
                ? FileManager.stations : line.getBranches().get(branch);

        Station station = chooseStation(stations);
        if (station == null) return;

        boolean success = add
                ? line.addStationToBranch(branch, station)
                : line.removeStationFromBranch(
                        branch, station.getStationId());

        if (!success) {
            showMessage(add ? "Station already exists in branch!"
                    : "Could not remove station!");
            return;
        }

        saveChanges();
        showMessage(add ? "Station added to branch!"
                : "Station removed from branch!");
    }

    // REORDER BRANCH STATIONS
    private void reorderBranch() {
        MetroLine line = chooseLine();
        if (line == null) return;

        int branch = chooseBranch(line);
        if (branch == -1) return;

        Station station = chooseStation(line.getBranches().get(branch));
        if (station == null) return;

        String input = JOptionPane.showInputDialog(
                this, "Enter new position (1 - "
                + line.getBranches().get(branch).size() + "):");

        if (input == null) return;

        try {
            int position = Integer.parseInt(input);

            if (!line.reorderStationInBranch(
                    branch, station.getStationId(), position)) {
                showMessage("Invalid position!");
                return;
            }

            saveChanges();
            showMessage("Branch reordered successfully!");

        } catch (NumberFormatException e) {
            showMessage("Please enter a valid number!");
        }
    }

    // LIST LINES

private void listLines() {

    FileManager.loadStations();
    FileManager.loadLines();

    StringBuilder details = new StringBuilder();

    for (MetroLine line : FileManager.lines) {

        details.append(line.getLineId())
               .append(" - ")
               .append(line.getLineName())
               .append("\n");

        details.append("Main Route:\n");

        int i = 1;
        for (Station s : line.getStations()) {
            details.append(i++).append(". ")
                   .append(s.getName())
                   .append("\n");
        }

        int branchNo = 1;

        for (ArrayList<Station> branch : line.getBranches()) {

            details.append("\nBranch ")
                   .append(branchNo++)
                   .append(":\n");

            i = 1;
            for (Station s : branch) {
                details.append(i++).append(". ")
                       .append(s.getName())
                       .append("\n");
            }
        }

        details.append("\n-------------------------\n\n");
    }

    JTextArea area = new JTextArea(details.toString(), 20, 45);
    area.setEditable(false);
    area.setFont(new Font("Segoe UI", Font.PLAIN, 14));

    JOptionPane.showMessageDialog(
        this,
        new JScrollPane(area),
        "All Metro Lines",
        JOptionPane.INFORMATION_MESSAGE
    );
}


    // SAVE AND REFRESH
    private void saveChanges() {
        FileManager.saveLines();
        refreshTable();
    }

    // CLEAR FIELDS
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        table.clearSelection();
    }

    // MESSAGE
    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}
