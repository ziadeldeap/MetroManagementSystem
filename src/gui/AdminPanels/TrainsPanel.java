
package gui.AdminPanels;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.*;
import javax.swing.table.*;
import java.awt.*;

import models.Train;
import utils.FileManager;

public class TrainsPanel extends JPanel {

    // Colors
    private final Color HEADER = Color.decode("#702D45");
    private final Color NAVY = Color.decode("#243D63");
    private final Color ORANGE = Color.decode("#E99542");
    private final Color BG = Color.decode("#F2EEE8");
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = Color.decode("#34343B");
    private final Color GRAY = Color.decode("#777777");

    private JTextField idField, capacityField, searchField;
    private JComboBox<String> statusBox;
    private JButton addButton, updateButton, deleteButton, clearButton;
    private JTable trainTable;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;

    public TrainsPanel() {
        setLayout(new BorderLayout(0, 20));
        setBackground(BG);
        setBorder(new EmptyBorder(20, 25, 20, 25));

        createHeader();
        createContent();
        loadTable();

        addButton.addActionListener(e -> addTrain());
        updateButton.addActionListener(e -> updateTrain());
        deleteButton.addActionListener(e -> deleteTrain());
        clearButton.addActionListener(e -> clearFields());

        trainTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) fillFields();
        });
    }

    // Header
    private void createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("Train Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel("Manage metro trains");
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

    // Main Content
    private void createContent() {
        JPanel main = new JPanel(new BorderLayout(0, 20));
        main.setBackground(BG);
        main.add(createForm(), BorderLayout.NORTH);
        main.add(createTable(), BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);
    }

    // Panel Style
    private JPanel createPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 220, 215)),
                new EmptyBorder(20, 20, 20, 20)));
        return panel;
    }

    // Input Group
    private JPanel input(String title, JComponent field) {
        JPanel panel = new JPanel(new BorderLayout(0, 7));
        panel.setBackground(WHITE);

        JLabel label = new JLabel(title);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(GRAY);

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(150, 35));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215, 210, 205)),
                new EmptyBorder(5, 10, 5, 10)));

        panel.add(label, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }

    // Button
    private JButton button(String title, Color color) {
        JButton b = new JButton(title);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setForeground(WHITE);
        b.setBackground(color);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(125, 38));
        return b;
    }

    // Form
    private JPanel createForm() {
        JPanel form = createPanel();

        JLabel title = new JLabel("Train Information");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT);

        JPanel fields = new JPanel(new GridLayout(2, 2, 15, 12));
        fields.setBackground(WHITE);

        idField = new JTextField();
        capacityField = new JTextField();
        statusBox = new JComboBox<>(new String[]{"Active", "Maintenance"});

        fields.add(input("Train ID", idField));
        fields.add(input("Capacity", capacityField));
        fields.add(input("Service Status", statusBox));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.setBackground(WHITE);

        addButton = button("Add Train", NAVY);
        updateButton = button("Update", ORANGE);
        deleteButton = button("Delete", HEADER);
        clearButton = button("Clear", NAVY);

        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        JPanel center = new JPanel(new BorderLayout(0, 15));
        center.setBackground(WHITE);
        center.add(fields, BorderLayout.CENTER);
        center.add(buttons, BorderLayout.SOUTH);

        form.add(title, BorderLayout.NORTH);
        form.add(center, BorderLayout.CENTER);
        return form;
    }

    // Table
    private JPanel createTable() {
        JPanel panel = createPanel();

        JLabel title = new JLabel("All Trains");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT);

        searchField = new JTextField();
        searchField.setPreferredSize(new Dimension(220, 35));
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        model = new DefaultTableModel(
                new String[]{"Train ID", "Capacity", "Service Status"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        trainTable = new JTable(model);
        trainTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        trainTable.setRowHeight(35);
        trainTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        trainTable.setShowGrid(false);
        trainTable.setIntercellSpacing(new Dimension(0, 0));
        trainTable.setBackground(WHITE);
        trainTable.setForeground(TEXT);
        trainTable.setSelectionBackground(new Color(230, 220, 220));
        trainTable.setSelectionForeground(TEXT);
        trainTable.setFillsViewportHeight(true);

        trainTable.getTableHeader().setPreferredSize(new Dimension(0, 40));
        trainTable.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable t, Object v, boolean s, boolean f, int r, int c) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(
                        t, v, s, f, r, c);
                l.setBackground(NAVY);
                l.setForeground(WHITE);
                l.setFont(new Font("Segoe UI", Font.BOLD, 13));
                l.setHorizontalAlignment(SwingConstants.CENTER);
                l.setOpaque(true);
                return l;
            }
        });

        sorter = new TableRowSorter<>(model);
        trainTable.setRowSorter(sorter);

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            private void filter() {
                String s = searchField.getText().trim();
                sorter.setRowFilter(s.isEmpty() ? null :
                        RowFilter.regexFilter(
                                "(?i)" + java.util.regex.Pattern.quote(s)));
            }

            public void insertUpdate(DocumentEvent e) { filter(); }
            public void removeUpdate(DocumentEvent e) { filter(); }
            public void changedUpdate(DocumentEvent e) { filter(); }
        });

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(WHITE);
        top.add(title, BorderLayout.WEST);
        top.add(searchField, BorderLayout.EAST);

        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(trainTable), BorderLayout.CENTER);
        return panel;
    }

    // Load Table
    private void loadTable() {
        model.setRowCount(0);
        for (Train t : FileManager.trains)
            model.addRow(new Object[]{
                t.getTrainId(), t.getCapacity(), t.getServiceStatus()
            });
    }

    // Clear Fields
    private void clearFields() {
        idField.setText("");
        capacityField.setText("");
        statusBox.setSelectedIndex(0);
        trainTable.clearSelection();
    }

    // Validate Capacity
    private Integer getCapacity() {
        try {
            int capacity = Integer.parseInt(capacityField.getText().trim());
            if (capacity <= 0) throw new NumberFormatException();
            return capacity;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Capacity must be a valid number greater than zero!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    // Messages
    private void message(String text, String title, int type) {
        JOptionPane.showMessageDialog(this, text, title, type);
    }

    // Add Train
    private void addTrain() {
        String id = idField.getText().trim();

        if (id.isEmpty() || capacityField.getText().trim().isEmpty()) {
            message("Please fill in all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Integer capacity = getCapacity();
        if (capacity == null) return;

        if (Train.findTrainById(FileManager.trains, id) != null) {
            message("Train ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        FileManager.trains.add(new Train(id, capacity,
                statusBox.getSelectedItem().toString()));

        saveAndRefresh();
        message("Train added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    // Update Train
    private void updateTrain() {
        String id = idField.getText().trim();

        if (id.isEmpty() || capacityField.getText().trim().isEmpty()) {
            message("Please select a train and fill in all fields!",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Integer capacity = getCapacity();
        if (capacity == null) return;

        Train train = Train.findTrainById(FileManager.trains, id);

        if (train == null) {
            message("Train ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (JOptionPane.showConfirmDialog(this,
                "Are you sure you want to update this train?",
                "Confirm Update", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION)
            return;

        train.updateTrainDetails(capacity, statusBox.getSelectedItem().toString());
        saveAndRefresh();
        message("Train updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    // Delete Train
    private void deleteTrain() {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            message("Please select a train to delete!",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Train train = Train.findTrainById(FileManager.trains, id);

        if (train == null) {
            message("Train ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete train: " + id + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE) != JOptionPane.YES_OPTION)
            return;

        FileManager.trains.remove(train);
        saveAndRefresh();
        message("Train deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    // Save and Refresh
    private void saveAndRefresh() {
        FileManager.saveTrain();
        loadTable();
        clearFields();
    }

    // Select Table Row
    private void fillFields() {
        int row = trainTable.getSelectedRow();
        if (row == -1) return;

        row = trainTable.convertRowIndexToModel(row);

        idField.setText(model.getValueAt(row, 0).toString());
        capacityField.setText(model.getValueAt(row, 1).toString());
        statusBox.setSelectedItem(model.getValueAt(row, 2).toString());
    }
}
