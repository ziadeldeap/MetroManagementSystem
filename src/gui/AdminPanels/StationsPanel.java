
package gui.AdminPanels;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.*;
import java.awt.*;
import java.util.regex.Pattern;

import models.Station;
import utils.FileManager;

public class StationsPanel extends JPanel {

    // Colors
    private static final Color HEADER = Color.decode("#702D45");
    private static final Color SIDEBAR = Color.decode("#243D63");
    private static final Color PRIMARY = Color.decode("#243D63");
    private static final Color SECONDARY = Color.decode("#E99542");
    private static final Color BACKGROUND = Color.decode("#F2EEE8");
    private static final Color PANEL = Color.WHITE;
    private static final Color TEXT = Color.decode("#34343B");
    private static final Color SUBTEXT = Color.decode("#777777");

    // Components
    private JTextField idField, nameField, locationField, searchField;
    private JButton addButton, updateButton, deleteButton, clearButton;
    private JTable stationsTable;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;

    public StationsPanel() {
        setLayout(new BorderLayout(0, 20));
        setBackground(BACKGROUND);
        setBorder(new EmptyBorder(20, 25, 20, 25));

        createHeader();
        createMainContent();
        loadStationsIntoTable();

        addButton.addActionListener(e -> addStation());
        updateButton.addActionListener(e -> updateStation());
        deleteButton.addActionListener(e -> deleteStation());
        clearButton.addActionListener(e -> clearFields());

        stationsTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) fillFieldsFromTable();
        });
    }

    // ================= HEADER =================

    private void createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("Stations Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Manage metro stations");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(230, 220, 220));

        JPanel text = new JPanel();
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.setBackground(HEADER);
        text.add(title);
        text.add(Box.createVerticalStrut(5));
        text.add(subtitle);

        header.add(text, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);
    }

    // ================= MAIN CONTENT =================

    private void createMainContent() {
        JPanel main = new JPanel(new BorderLayout(0, 20));
        main.setBackground(BACKGROUND);

        main.add(createFormPanel(), BorderLayout.NORTH);
        main.add(createTablePanel(), BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);
    }

    // ================= FORM PANEL =================

    private JPanel createFormPanel() {
        JPanel form = createCard(new BorderLayout(0, 15));

        JLabel title = new JLabel("Station Information");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT);

        JPanel fields = new JPanel(new GridLayout(2, 2, 15, 12));
        fields.setBackground(PANEL);

        idField = new JTextField();
        nameField = new JTextField();
        locationField = new JTextField();

        fields.add(createInputGroup("Station ID", idField));
        fields.add(createInputGroup("Station Name", nameField));
        fields.add(createInputGroup("Location", locationField));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.setBackground(PANEL);

        addButton = createButton("Add Station", PRIMARY);
        updateButton = createButton("Update", SECONDARY);
        deleteButton = createButton("Delete", HEADER);
        clearButton = createButton("Clear", SIDEBAR);

        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        JPanel center = new JPanel(new BorderLayout(0, 15));
        center.setBackground(PANEL);
        center.add(fields, BorderLayout.CENTER);
        center.add(buttons, BorderLayout.SOUTH);

        form.add(title, BorderLayout.NORTH);
        form.add(center, BorderLayout.CENTER);

        return form;
    }

    // ================= INPUT GROUP =================

    private JPanel createInputGroup(String text, JTextField field) {
        JPanel panel = new JPanel(new BorderLayout(0, 7));
        panel.setBackground(PANEL);

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(SUBTEXT);

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(150, 35));
        field.setBackground(BACKGROUND);
        field.setForeground(TEXT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215, 210, 205)),
                new EmptyBorder(5, 10, 5, 10)
        ));

        panel.add(label, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);

        return panel;
    }

    // ================= BUTTON =================

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(125, 38));

        return button;
    }

    // ================= TABLE PANEL =================

    private JPanel createTablePanel() {
        JPanel panel = createCard(new BorderLayout(0, 15));

        JLabel title = new JLabel("All Stations");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT);

        searchField = new JTextField();
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setPreferredSize(new Dimension(220, 35));
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215, 210, 205)),
                new EmptyBorder(5, 10, 5, 10)
        ));

        tableModel = new DefaultTableModel(
                new String[]{"Station ID", "Station Name", "Location"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        stationsTable = new JTable(tableModel);
        stationsTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        stationsTable.setRowHeight(35);
        stationsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        stationsTable.setShowGrid(false);
        stationsTable.setIntercellSpacing(new Dimension(0, 0));
        stationsTable.setBackground(PANEL);
        stationsTable.setForeground(TEXT);
        stationsTable.setSelectionBackground(new Color(230, 220, 220));
        stationsTable.setSelectionForeground(TEXT);
        stationsTable.setFillsViewportHeight(true);

        // Table header
        JTableHeader header = stationsTable.getTableHeader();
        header.setPreferredSize(new Dimension(0, 40));
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean selected,
                    boolean focus, int row, int column) {

                JLabel label = (JLabel) super.getTableCellRendererComponent(
                        table, value, selected, focus, row, column);

                label.setBackground(PRIMARY);
                label.setForeground(Color.WHITE);
                label.setFont(new Font("Segoe UI", Font.BOLD, 13));
                label.setHorizontalAlignment(SwingConstants.CENTER);
                label.setOpaque(true);

                return label;
            }
        });

        // Sorting and searching
        sorter = new TableRowSorter<>(tableModel);
        stationsTable.setRowSorter(sorter);

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            private void filter() {
                String value = searchField.getText().trim();

                sorter.setRowFilter(value.isEmpty() ? null :
                        RowFilter.regexFilter(
                                "(?i)" + Pattern.quote(value)));
            }

            @Override
            public void insertUpdate(DocumentEvent e) { filter(); }

            @Override
            public void removeUpdate(DocumentEvent e) { filter(); }

            @Override
            public void changedUpdate(DocumentEvent e) { filter(); }
        });

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(PANEL);
        top.add(title, BorderLayout.WEST);
        top.add(searchField, BorderLayout.EAST);

        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(stationsTable), BorderLayout.CENTER);

        return panel;
    }

    // ================= REUSABLE CARD =================

    private JPanel createCard(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setBackground(PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 220, 215)),
                new EmptyBorder(20, 20, 20, 20)
        ));
        return panel;
    }

    // ================= MESSAGES =================

    private void showMessage(String message, String title, int type) {
        JOptionPane.showMessageDialog(this, message, title, type);
    }

    // ================= LOAD STATIONS =================

    private void loadStationsIntoTable() {
        FileManager.loadStations();
        tableModel.setRowCount(0);

        for (Station s : FileManager.stations) {
            tableModel.addRow(new Object[]{
                s.getStationId(), s.getName(), s.getLocation()
            });
        }
    }

    // ================= CLEAR FIELDS =================

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        locationField.setText("");
        stationsTable.clearSelection();
    }

    // ================= ADD STATION =================

    private void addStation() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String location = locationField.getText().trim();

        if (id.isEmpty() || name.isEmpty() || location.isEmpty()) {
            showMessage("Please fill in all fields!", "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        FileManager.loadStations();

        if (Station.findStationById(FileManager.stations, id) != null) {
            showMessage("Station ID already exists!", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        FileManager.stations.add(new Station(id, name, location));
        FileManager.saveStations();
        loadStationsIntoTable();
        clearFields();

        showMessage("Station added successfully!", "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // ================= UPDATE STATION =================

    private void updateStation() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String location = locationField.getText().trim();

        if (id.isEmpty() || name.isEmpty() || location.isEmpty()) {
            showMessage("Please select a station and fill in all fields!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        FileManager.loadStations();

        Station existing = Station.findStationById(FileManager.stations, id);

        if (existing == null) {
            showMessage("Station ID not found!", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int result = JOptionPane.showConfirmDialog(
                this, "Are you sure you want to update this station?",
                "Confirm Update", JOptionPane.YES_NO_OPTION);

        if (result != JOptionPane.YES_OPTION) return;

        int index = FileManager.stations.indexOf(existing);
        FileManager.stations.set(index, new Station(id, name, location));

        FileManager.saveStations();
        loadStationsIntoTable();
        clearFields();

        showMessage("Station updated successfully!", "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // ================= DELETE STATION =================

    private void deleteStation() {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            showMessage("Please select a station to delete!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        FileManager.loadStations();

        Station existing = Station.findStationById(FileManager.stations, id);

        if (existing == null) {
            showMessage("Station ID not found!", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int result = JOptionPane.showConfirmDialog(
                this, "Are you sure you want to delete station: " + id + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (result != JOptionPane.YES_OPTION) return;

        FileManager.stations.remove(existing);
        FileManager.saveStations();
        loadStationsIntoTable();
        clearFields();

        showMessage("Station deleted successfully!", "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // ================= TABLE SELECTION =================

    private void fillFieldsFromTable() {
        int selected = stationsTable.getSelectedRow();

        if (selected == -1) return;

        int row = stationsTable.convertRowIndexToModel(selected);

        idField.setText(tableModel.getValueAt(row, 0).toString());
        nameField.setText(tableModel.getValueAt(row, 1).toString());
        locationField.setText(tableModel.getValueAt(row, 2).toString());
    }
}
