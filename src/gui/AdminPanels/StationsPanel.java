package gui.AdminPanels;

import gui.Dialogs;
import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import models.Station;
import utils.FileManager;


public class StationsPanel extends JPanel{
    private final Color Header_Color = Color.decode("#702D45");
    private final Color SIDEBAR_Color = Color.decode("#243D63");
    private final Color PRIMARY_BUTTON_COLOR = Color.decode("#243D63");
    private final Color SECONDARY_BUTTON_COLOR  = Color.decode("#E99542");
    private final Color BACKGROUND_COLOR   = Color.decode("#F2EEE8");
    private final Color PANEL_COLOR = Color.decode("#FFFFFF");
    private final Color PRIMARY_TEXT_COLOR = Color.decode("#34343B");
    private final Color SECONDARY_TEXT_COLOR = Color.decode("#777777");

    private JTextField idField;
    private JTextField nameField;
    private JTextField locationField;
    private JTextField searchField;
    
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;

    private JTable stationsTable;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;

     public StationsPanel() {

        setLayout(new BorderLayout(0, 20));
        setBackground(BACKGROUND_COLOR);

        setBorder(new EmptyBorder(20, 25, 20, 25));

        createHeader();
        createMainContent();
    }
    private void createHeader(){
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Header_Color);
        headerPanel.setBorder(new EmptyBorder(20,25,20,25));
        
        JLabel titleLabel = new JLabel("Stations Management");
        titleLabel.setFont(new Font("Segoe UI",Font.BOLD,26));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel(
                "Manage metro stations"
        );
        
        subtitleLabel.setFont(new Font("Segoe UI",Font.PLAIN,14));
        subtitleLabel.setForeground(new Color(230,220,220));
        
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel,BoxLayout.Y_AXIS));
        textPanel.setBackground(Header_Color);
        
        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(subtitleLabel);
        
        headerPanel.add(textPanel,BorderLayout.WEST);
        
        add(headerPanel,BorderLayout.NORTH);
        
    }
    
    private void createMainContent(){
        JPanel mainPanel = new JPanel(new BorderLayout(0,20));
        mainPanel.setBackground(BACKGROUND_COLOR);
        JPanel formPanel = createFormPanel();
        JPanel tablePanel = createTablePanel();
        
        mainPanel.add(formPanel,BorderLayout.NORTH);
        mainPanel.add(tablePanel,BorderLayout.CENTER);
        
        add(mainPanel,BorderLayout.CENTER);

    }
    
    private JPanel createFormPanel(){
        JPanel formPanel = new JPanel(new BorderLayout(0,15));
        formPanel.setBackground(PANEL_COLOR);
        
        formPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(225,220,215)),
                        new EmptyBorder(20,20,20,20)
                )
        );
        
        JLabel formTitle = new JLabel("Station Information");
        
        formTitle.setFont(new Font("Segoe UI",Font.BOLD,18));
        formTitle.setForeground(PRIMARY_TEXT_COLOR);
        
        JPanel fieldsPanel = new JPanel(new GridLayout(2,2,15,12));
        fieldsPanel.setBackground(PANEL_COLOR);
        
        idField = new JTextField();
        nameField = new JTextField();
        locationField = new JTextField();
        
        fieldsPanel.add(createInputGroup("Station ID",idField));
        fieldsPanel.add(createInputGroup("Station Name",nameField));
        fieldsPanel.add(createInputGroup("Location",locationField));
        
        JPanel buttonsPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT,10,0) 
        );
        buttonsPanel.setBackground(PANEL_COLOR);
        
        addButton = createButton(
                "Add Station",
                PRIMARY_BUTTON_COLOR
        );
        updateButton = createButton(
                "Update",
                SECONDARY_BUTTON_COLOR
        );
        deleteButton = createButton(
                "Delete",
                Header_Color
        );
        clearButton = createButton(
                "Clear",
                SIDEBAR_Color
        );
        
        buttonsPanel.add(addButton);
        buttonsPanel.add(updateButton);
        buttonsPanel.add(deleteButton);
        buttonsPanel.add(clearButton);
        
        JPanel centerPanel = new JPanel(new BorderLayout(0,15));
        centerPanel.setBackground(PANEL_COLOR);
        
        centerPanel.add(fieldsPanel,BorderLayout.CENTER);
        centerPanel.add(buttonsPanel, BorderLayout.SOUTH);
        
        formPanel.add(formTitle,BorderLayout.NORTH);
        formPanel.add(centerPanel,BorderLayout.CENTER);
        
        return formPanel;
    }
    
    private JPanel createInputGroup(String LabelText,JTextField textField){
        JPanel panel = new JPanel(new BorderLayout(0,7));
        panel.setBackground(PANEL_COLOR);
        JLabel label = new JLabel(LabelText);
        
        label.setFont(new Font("Segoe UI",Font.BOLD,13));
        label.setForeground(SECONDARY_TEXT_COLOR);
        
        textField.setFont(new Font("Segoe UI",Font.PLAIN,14));
        textField.setPreferredSize(new Dimension(150,35));
        
        textField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(215,210,205)
                        ),
                        new EmptyBorder(5,10,5,10)
                )
        );
        
        textField.setBackground(BACKGROUND_COLOR);
        textField.setForeground(PRIMARY_TEXT_COLOR);
        
        panel.add(label,BorderLayout.NORTH);
        panel.add(textField,BorderLayout.CENTER);
        
        return panel;
    }
    
    private JButton createButton(
            String text,
            Color color
    ){
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI",Font.BOLD,13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(Cursor.HAND_CURSOR);
        
        button.setPreferredSize(new Dimension(125,38));
        return button;
    }
    
    private JPanel createTablePanel(){
        JPanel tablePanel = new JPanel(new BorderLayout(0,15));
        
        tablePanel.setBackground(PANEL_COLOR);
        tablePanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225,220,215)
                        ),
                        new EmptyBorder(20,20,20,20)
                )
        );
        JLabel tableTitle = new JLabel("All Stations");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        tableTitle.setForeground(PRIMARY_TEXT_COLOR);
        
        // search field
        
        searchField = new JTextField();
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setPreferredSize(new Dimension(220,35));
        searchField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(215,210,205)
                                ),
                        new EmptyBorder(5,10,5,10)
                )
        );
// table model
        tableModel = new DefaultTableModel(
                new String[]{
                    "Station ID",
                    "Station Name",
                    "Location"
                },0
        ){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        
        stationsTable = new JTable(tableModel);
        stationsTable.setFont(
                new Font("Segoe UI",Font.PLAIN,13)
        );
        stationsTable.setRowHeight(35);
        stationsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        stationsTable.setShowGrid(false);
        stationsTable.setIntercellSpacing(new Dimension(0,0));
        stationsTable.getTableHeader().setForeground(Color.WHITE);
        stationsTable.getTableHeader().setFont(new Font("Segoe UI",Font.BOLD,13));
        stationsTable.getTableHeader().setPreferredSize(new Dimension(0,40));
        
        // table sorter
        sorter = new TableRowSorter<>(tableModel);
        
        stationsTable.setRowSorter(sorter);
        
        //search filter
        searchField.getDocument().addDocumentListener(
                new DocumentListener(){
                    private void filterTable(){
                        String text = searchField.getText().trim();
                        if (text.isEmpty()) {
                            sorter.setRowFilter(null);
                        } else {
                            sorter.setRowFilter(
                                RowFilter.regexFilter(
                                    "(?i)" + java.util.regex.Pattern.quote(text)
                            )
                    );
                        }
                    }
                
            @Override
            public void insertUpdate(DocumentEvent e) {
                filterTable();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filterTable();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filterTable();
            }
                
});
    JScrollPane scrollPane = new JScrollPane(stationsTable);

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder()
        );


        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.setBackground(PANEL_COLOR);

        topPanel.add(tableTitle, BorderLayout.WEST);
        topPanel.add(searchField, BorderLayout.EAST);


        tablePanel.add(topPanel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        return tablePanel;
    }




 }

