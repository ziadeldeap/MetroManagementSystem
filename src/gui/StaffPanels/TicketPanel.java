package gui.StaffPanels;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.*;
import java.awt.*;
import java.util.regex.Pattern;

import models.Station;
import models.Ticket;
import utils.FileManager;

public class TicketPanel extends JPanel {

    private static final Color HEADER = Color.decode("#702D45");
    private static final Color SIDEBAR = Color.decode("#243D63");
    private static final Color PRIMARY = Color.decode("#243D63");
    private static final Color SECONDARY = Color.decode("#E99542");
    private static final Color BACKGROUND = Color.decode("#F2EEE8");
    private static final Color PANEL = Color.WHITE;
    private static final Color TEXT = Color.decode("#34343B");
    private static final Color SUBTEXT = Color.decode("#777777");

    private JTextField ticketIdField, stationsField, typeField, priceField, searchField;
    private JComboBox<String> startStationBox, destinationBox;
    private JButton issueButton, consumeButton, refundButton, refreshButton, clearButton;
    private JTable ticketsTable;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;

    public TicketPanel() {
        setLayout(new BorderLayout(0, 20));
        setBackground(BACKGROUND);
        setBorder(new EmptyBorder(20, 25, 20, 25));

        createHeader();
        createMainContent();
        loadStationCombos();
        loadTicketsIntoTable();

        issueButton.addActionListener(e -> issueTicket());
        consumeButton.addActionListener(e -> consumeTicket());
        refundButton.addActionListener(e -> refundTicket());
        refreshButton.addActionListener(e -> {
            loadStationCombos();
            loadTicketsIntoTable();
        });
        clearButton.addActionListener(e -> clearFields());

        stationsField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { updatePreview(); }

            @Override
            public void removeUpdate(DocumentEvent e) { updatePreview(); }

            @Override
            public void changedUpdate(DocumentEvent e) { updatePreview(); }
        });

        ticketsTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) fillFieldsFromTable();
        });
    }

    private void createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("Tickets Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Issue, validate, consume, and refund passenger tickets");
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

        JLabel title = new JLabel("Ticket Information");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT);

        JPanel fields = new JPanel(new GridLayout(2, 3, 15, 12));
        fields.setBackground(PANEL);

        ticketIdField = new JTextField();
        ticketIdField.setEditable(false);

        startStationBox = new JComboBox<>();
        destinationBox = new JComboBox<>();
        stationsField = new JTextField();

        typeField = new JTextField();
        typeField.setEditable(false);

        priceField = new JTextField();
        priceField.setEditable(false);

        fields.add(createInputGroup("Ticket ID (Auto)", ticketIdField));
        fields.add(createComboGroup("Start Station", startStationBox));
        fields.add(createComboGroup("Destination Station", destinationBox));
        fields.add(createInputGroup("Stations Count (1 - 39)", stationsField));
        fields.add(createInputGroup("Ticket Type (Auto)", typeField));
        fields.add(createInputGroup("Price - EGP (Auto)", priceField));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.setBackground(PANEL);

        issueButton = createButton("Issue Ticket", PRIMARY);
        consumeButton = createButton("Consume Ride", SECONDARY);
        refundButton = createButton("Refund Ticket", HEADER);
        refreshButton = createButton("Refresh", SIDEBAR);
        clearButton = createButton("Clear", SUBTEXT);

        buttons.add(issueButton);
        buttons.add(consumeButton);
        buttons.add(refundButton);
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
        button.setPreferredSize(new Dimension(122, 38));

        return button;
    }

    private JPanel createTablePanel() {
        JPanel panel = createCard(new BorderLayout(0, 15));

        JLabel title = new JLabel("All Tickets");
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
                new String[]{"Ticket ID", "Trip ID", "Type", "Start", "Destination", "Stations", "Price", "Issue Date", "Status"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        ticketsTable = new JTable(tableModel);
        ticketsTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        ticketsTable.setRowHeight(35);
        ticketsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        ticketsTable.setShowGrid(false);
        ticketsTable.setIntercellSpacing(new Dimension(0, 0));
        ticketsTable.setBackground(PANEL);
        ticketsTable.setForeground(TEXT);
        ticketsTable.setSelectionBackground(new Color(230, 220, 220));
        ticketsTable.setSelectionForeground(TEXT);
        ticketsTable.setFillsViewportHeight(true);

        JTableHeader header = ticketsTable.getTableHeader();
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
        ticketsTable.setRowSorter(sorter);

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
        panel.add(new JScrollPane(ticketsTable), BorderLayout.CENTER);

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

    private void updatePreview() {
        String text = stationsField.getText().trim();
        try {
            int stations = Integer.parseInt(text);
            if (stations > 0 && stations <= 9) {
                typeField.setText("One Line");
                priceField.setText("10.0");
            } else if (stations >= 10 && stations <= 16) {
                typeField.setText("Two Lines");
                priceField.setText("12.0");
            } else if (stations >= 17 && stations <= 23) {
                typeField.setText("Three Lines");
                priceField.setText("16.0");
            } else if (stations >= 24 && stations <= 39) {
                typeField.setText("Four Lines");
                priceField.setText("20.0");
            } else {
                typeField.setText("");
                priceField.setText("");
            }
        } catch (NumberFormatException ex) {
            typeField.setText("");
            priceField.setText("");
        }
    }

    private void loadStationCombos() {
        FileManager.loadStations();
        startStationBox.removeAllItems();
        destinationBox.removeAllItems();

        for (Station s : FileManager.stations) {
            startStationBox.addItem(s.getName());
            destinationBox.addItem(s.getName());
        }
    }

    private void loadTicketsIntoTable() {
        FileManager.loadTickets();
        tableModel.setRowCount(0);

        for (Ticket t : FileManager.tickets) {
            tableModel.addRow(new Object[]{
                t.getId(),
                t.getTripId(),
                t.getTypeName(),
                t.getStart(),
                t.getDestination(),
                t.getStations(),
                t.getPrice(),
                t.getIssueDate() != null ? t.getIssueDate().toString() : "",
                t.getStatus() != null ? t.getStatus().name() : ""
            });
        }
    }

    private void clearFields() {
        ticketIdField.setText("");
        stationsField.setText("");
        typeField.setText("");
        priceField.setText("");
        if (startStationBox.getItemCount() > 0) startStationBox.setSelectedIndex(0);
        if (destinationBox.getItemCount() > 0) destinationBox.setSelectedIndex(0);
        ticketsTable.clearSelection();
    }

    private void issueTicket() {
        String stationsText = stationsField.getText().trim();

        if (stationsText.isEmpty()
                || startStationBox.getSelectedItem() == null
                || destinationBox.getSelectedItem() == null) {
            showMessage("Please select stations and enter the stations count!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String start = startStationBox.getSelectedItem().toString();
        String destination = destinationBox.getSelectedItem().toString();

        if (start.equals(destination)) {
            showMessage("Start and destination stations cannot be the same!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int stations = Integer.parseInt(stationsText);
            FileManager.loadTickets();

            Ticket newTicket = Ticket.issue(start, destination, stations);
            FileManager.tickets.add(newTicket);
            FileManager.saveTickets();
            loadTicketsIntoTable();
            clearFields();

            showMessage("Ticket #" + newTicket.getId() + " (" + newTicket.getTypeName()
                    + " - " + newTicket.getPrice() + " EGP) issued successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            showMessage("Please enter a valid whole number for stations count!",
                    "Format Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            showMessage("Stations count must be between 1 and 39!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void consumeTicket() {
        String idText = ticketIdField.getText().trim();

        if (idText.isEmpty()) {
            showMessage("Please select a ticket from the table first!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        FileManager.loadTickets();
        Ticket existing = Ticket.findTicketById(FileManager.tickets, Integer.parseInt(idText));

        if (existing == null) {
            showMessage("Ticket not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String exitStation = (String) JOptionPane.showInputDialog(
                this,
                "Confirm exit station for Ticket #" + existing.getId() + ":",
                "Consume Ride",
                JOptionPane.QUESTION_MESSAGE,
                null,
                null,
                existing.getDestination()
        );

        if (exitStation == null) return;

        if (!existing.consumeRide(exitStation.trim())) {
            showMessage("Cannot consume ticket! Either it is not ACTIVE or the exit station does not match.",
                    "Invalid Ticket", JOptionPane.ERROR_MESSAGE);
            return;
        }

        FileManager.saveTickets();
        loadTicketsIntoTable();
        clearFields();

        showMessage("Ticket #" + existing.getId() + " marked as USED!",
                "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void refundTicket() {
        String idText = ticketIdField.getText().trim();

        if (idText.isEmpty()) {
            showMessage("Please select a ticket to refund!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        FileManager.loadTickets();
        Ticket existing = Ticket.findTicketById(FileManager.tickets, Integer.parseInt(idText));

        if (existing == null) {
            showMessage("Ticket not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this, "Are you sure you want to refund Ticket #" + existing.getId() + "?",
                "Confirm Refund", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm != JOptionPane.YES_OPTION) return;

        if (!existing.cancelAndRefund()) {
            showMessage("Only ACTIVE tickets can be refunded!",
                    "Refund Failed", JOptionPane.ERROR_MESSAGE);
            return;
        }

        FileManager.saveTickets();
        loadTicketsIntoTable();
        clearFields();

        showMessage("Ticket #" + existing.getId() + " refunded successfully!",
                "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void fillFieldsFromTable() {
        int selected = ticketsTable.getSelectedRow();
        if (selected == -1) return;

        int row = ticketsTable.convertRowIndexToModel(selected);

        ticketIdField.setText(tableModel.getValueAt(row, 0).toString());
        typeField.setText(tableModel.getValueAt(row, 2).toString());
        startStationBox.setSelectedItem(tableModel.getValueAt(row, 3).toString());
        destinationBox.setSelectedItem(tableModel.getValueAt(row, 4).toString());
        stationsField.setText(tableModel.getValueAt(row, 5).toString());
        priceField.setText(tableModel.getValueAt(row, 6).toString());
    }
}