package gui.StaffPanels;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

import models.MetroLine;
import models.Train;
import models.TripSchedule;
import utils.FileManager;

public class SchedulePanel extends JPanel {

    private static final Color HEADER = Color.decode("#702D45");
    private static final Color SIDEBAR = Color.decode("#243D63");
    private static final Color PRIMARY = Color.decode("#243D63");
    private static final Color SECONDARY = Color.decode("#E99542");
    private static final Color BACKGROUND = Color.decode("#F2EEE8");
    private static final Color PANEL = Color.WHITE;
    private static final Color TEXT = Color.decode("#34343B");
    private static final Color SUBTEXT = Color.decode("#777777");

    private JTextField tripIdField, departureField, arrivalField, searchField;
    private JComboBox<String> trainBox, lineBox, statusBox;
    private JButton addButton, updateButton, cancelButton, refreshButton, clearButton;
    private JTable schedulesTable;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;

    public SchedulePanel() {
        setLayout(new BorderLayout(0, 20));
        setBackground(BACKGROUND);
        setBorder(new EmptyBorder(20, 25, 20, 25));

        createHeader();
        createMainContent();
        loadCombos();
        loadSchedulesIntoTable();

        addButton.addActionListener(e -> addSchedule());
        updateButton.addActionListener(e -> updateSchedule());
        cancelButton.addActionListener(e -> cancelSchedule());
        refreshButton.addActionListener(e -> {
            loadCombos();
            loadSchedulesIntoTable();
        });
        clearButton.addActionListener(e -> clearFields());

        schedulesTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) fillFieldsFromTable();
        });
    }

    private void createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("Schedules Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Manage metro trip schedules and prevent train conflicts");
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

    private void createMainContent() {
        JPanel main = new JPanel(new BorderLayout(0, 20));
        main.setBackground(BACKGROUND);

        main.add(createFormPanel(), BorderLayout.NORTH);
        main.add(createTablePanel(), BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);
    }

    private JPanel createFormPanel() {
        JPanel form = createCard(new BorderLayout(0, 15));

        JLabel title = new JLabel("Trip Schedule Information");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT);

        JPanel fields = new JPanel(new GridLayout(2, 3, 15, 12));
        fields.setBackground(PANEL);

        tripIdField = new JTextField();
        trainBox = new JComboBox<>();
        lineBox = new JComboBox<>();
        departureField = new JTextField();
        arrivalField = new JTextField();
        statusBox = new JComboBox<>(new String[]{"Scheduled", "Delayed", "Cancelled", "Completed"});

        fields.add(createInputGroup("Trip ID", tripIdField));
        fields.add(createComboGroup("Train ID", trainBox));
        fields.add(createComboGroup("Line ID", lineBox));
        fields.add(createInputGroup("Departure (YYYY-MM-DDTHH:MM)", departureField));
        fields.add(createInputGroup("Arrival (YYYY-MM-DDTHH:MM)", arrivalField));
        fields.add(createComboGroup("Status", statusBox));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.setBackground(PANEL);

        addButton = createButton("Add Trip", PRIMARY);
        updateButton = createButton("Update", SECONDARY);
        cancelButton = createButton("Cancel Trip", HEADER);
        refreshButton = createButton("Refresh", SIDEBAR);
        clearButton = createButton("Clear", SUBTEXT);

        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(cancelButton);
        buttons.add(refreshButton);
        buttons.add(clearButton);

        JPanel center = new JPanel(new BorderLayout(0, 15));
        center.setBackground(PANEL);
        center.add(fields, BorderLayout.CENTER);
        center.add(buttons, BorderLayout.SOUTH);

        form.add(title, BorderLayout.NORTH);
        form.add(center, BorderLayout.CENTER);

        return form;
    }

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

    private JPanel createComboGroup(String text, JComboBox<String> box) {
        JPanel panel = new JPanel(new BorderLayout(0, 7));
        panel.setBackground(PANEL);

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(SUBTEXT);

        box.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        box.setPreferredSize(new Dimension(150, 35));
        box.setBackground(BACKGROUND);
        box.setForeground(TEXT);
        box.setBorder(BorderFactory.createLineBorder(new Color(215, 210, 205)));

        panel.add(label, BorderLayout.NORTH);
        panel.add(box, BorderLayout.CENTER);

        return panel;
    }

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

    private JPanel createTablePanel() {
        JPanel panel = createCard(new BorderLayout(0, 15));

        JLabel title = new JLabel("All Schedules");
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
                new String[]{"Trip ID", "Train ID", "Line ID", "Departure", "Arrival", "Status"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        schedulesTable = new JTable(tableModel);
        schedulesTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        schedulesTable.setRowHeight(35);
        schedulesTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        schedulesTable.setShowGrid(false);
        schedulesTable.setIntercellSpacing(new Dimension(0, 0));
        schedulesTable.setBackground(PANEL);
        schedulesTable.setForeground(TEXT);
        schedulesTable.setSelectionBackground(new Color(230, 220, 220));
        schedulesTable.setSelectionForeground(TEXT);
        schedulesTable.setFillsViewportHeight(true);

        JTableHeader header = schedulesTable.getTableHeader();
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

        sorter = new TableRowSorter<>(tableModel);
        schedulesTable.setRowSorter(sorter);

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            private void filter() {
                String value = searchField.getText().trim();
                sorter.setRowFilter(value.isEmpty() ? null :
                        RowFilter.regexFilter("(?i)" + Pattern.quote(value)));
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
        panel.add(new JScrollPane(schedulesTable), BorderLayout.CENTER);

        return panel;
    }

    private JPanel createCard(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setBackground(PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 220, 215)),
                new EmptyBorder(20, 20, 20, 20)
        ));
        return panel;
    }

    private void showMessage(String message, String title, int type) {
        JOptionPane.showMessageDialog(this, message, title, type);
    }

    private void loadCombos() {
        FileManager.loadTrain();
        FileManager.loadLines();

        trainBox.removeAllItems();
        for (Train t : FileManager.trains) {
            trainBox.addItem(t.getTrainId());
        }

        lineBox.removeAllItems();
        for (MetroLine l : FileManager.lines) {
            lineBox.addItem(l.getLineId());
        }
    }

    private void loadSchedulesIntoTable() {
        FileManager.loadSchedules();
        tableModel.setRowCount(0);

        for (TripSchedule trip : FileManager.schedules) {
            tableModel.addRow(new Object[]{
                trip.getTripId(),
                trip.getTrainId(),
                trip.getLineId(),
                trip.getDepartureTime().toString(),
                trip.getArrivalTime().toString(),
                trip.getStatus()
            });
        }
    }

    private void clearFields() {
        tripIdField.setText("");
        departureField.setText("");
        arrivalField.setText("");
        if (trainBox.getItemCount() > 0) trainBox.setSelectedIndex(0);
        if (lineBox.getItemCount() > 0) lineBox.setSelectedIndex(0);
        statusBox.setSelectedIndex(0);
        schedulesTable.clearSelection();
    }

    private TripSchedule findTripById(String id) {
        for (TripSchedule trip : FileManager.schedules) {
            if (trip.getTripId().equalsIgnoreCase(id)) {
                return trip;
            }
        }
        return null;
    }

    private void addSchedule() {
        String tripId = tripIdField.getText().trim();
        String depText = departureField.getText().trim();
        String arrText = arrivalField.getText().trim();

        if (tripId.isEmpty() || depText.isEmpty() || arrText.isEmpty()
                || trainBox.getSelectedItem() == null || lineBox.getSelectedItem() == null) {
            showMessage("Please fill in all fields!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        FileManager.loadSchedules();

        if (findTripById(tripId) != null) {
            showMessage("Trip ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            LocalDateTime departure = LocalDateTime.parse(depText);
            LocalDateTime arrival = LocalDateTime.parse(arrText);

            if (!arrival.isAfter(departure)) {
                showMessage("Arrival time must be after departure time!", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String trainId = trainBox.getSelectedItem().toString();
            String lineId = lineBox.getSelectedItem().toString();
            String status = statusBox.getSelectedItem().toString();

            TripSchedule newTrip = new TripSchedule(tripId, trainId, lineId, departure, arrival, status);

            if (FileManager.hasScheduleConflict(newTrip)) {
                showMessage("Schedule conflict! This train already has an overlapping trip.", "Conflict Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            FileManager.schedules.add(newTrip);
            FileManager.saveSchedules();
            loadSchedulesIntoTable();
            clearFields();

            showMessage("Trip schedule added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (DateTimeParseException ex) {
            showMessage("Invalid date format! Use: YYYY-MM-DDTHH:MM (e.g. 2026-12-15T10:00)", "Format Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateSchedule() {
        String tripId = tripIdField.getText().trim();
        String depText = departureField.getText().trim();
        String arrText = arrivalField.getText().trim();

        if (tripId.isEmpty() || depText.isEmpty() || arrText.isEmpty()) {
            showMessage("Please select a trip and fill in all fields!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        FileManager.loadSchedules();
        TripSchedule existing = findTripById(tripId);

        if (existing == null) {
            showMessage("Trip ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            LocalDateTime newDep = LocalDateTime.parse(depText);
            LocalDateTime newArr = LocalDateTime.parse(arrText);

            if (!newArr.isAfter(newDep)) {
                showMessage("Arrival time must be after departure time!", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String trainId = trainBox.getSelectedItem().toString();
            String lineId = lineBox.getSelectedItem().toString();
            String newStatus = statusBox.getSelectedItem().toString();

            TripSchedule testTrip = new TripSchedule(tripId, trainId, lineId, newDep, newArr, newStatus);

            if (FileManager.hasScheduleConflict(testTrip)) {
                showMessage("Schedule conflict with another trip for this train!", "Conflict Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this, "Are you sure you want to update trip: " + tripId + "?",
                    "Confirm Update", JOptionPane.YES_NO_OPTION);

            if (confirm != JOptionPane.YES_OPTION) return;

            existing.setTrainId(trainId);
            existing.setLineId(lineId);
            existing.updateSchedule(newDep, newArr, newStatus);

            FileManager.saveSchedules();
            loadSchedulesIntoTable();
            clearFields();

            showMessage("Trip schedule updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (DateTimeParseException ex) {
            showMessage("Invalid date format! Use: YYYY-MM-DDTHH:MM", "Format Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cancelSchedule() {
        String tripId = tripIdField.getText().trim();

        if (tripId.isEmpty()) {
            showMessage("Please select a trip to cancel!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        FileManager.loadSchedules();
        TripSchedule existing = findTripById(tripId);

        if (existing == null) {
            showMessage("Trip ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this, "Are you sure you want to cancel trip: " + tripId + "?",
                "Confirm Cancel", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm != JOptionPane.YES_OPTION) return;

        existing.cancelTrip();
        FileManager.saveSchedules();
        loadSchedulesIntoTable();
        clearFields();

        showMessage("Trip cancelled successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void fillFieldsFromTable() {
        int selected = schedulesTable.getSelectedRow();
        if (selected == -1) return;

        int row = schedulesTable.convertRowIndexToModel(selected);

        tripIdField.setText(tableModel.getValueAt(row, 0).toString());
        trainBox.setSelectedItem(tableModel.getValueAt(row, 1).toString());
        lineBox.setSelectedItem(tableModel.getValueAt(row, 2).toString());
        departureField.setText(tableModel.getValueAt(row, 3).toString());
        arrivalField.setText(tableModel.getValueAt(row, 4).toString());
        statusBox.setSelectedItem(tableModel.getValueAt(row, 5).toString());
    }
}