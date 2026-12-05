import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DataTableFrame extends JFrame {

    JTable table;
    DefaultTableModel model;
    String[] columns;

    public DataTableFrame(String title, String[] columns,
                          String[][] data) {

        this.columns = columns;

        setTitle("Hostel Hub - " + title);
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel(columns, 0);

        for (String[] row : data) {
            model.addRow(row);
        }

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        JButton addButton = new JButton("Add");
        JButton deleteButton = new JButton("Delete");
        JButton backButton = new JButton("Back");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(backButton);

        addButton.addActionListener(e -> addRecord());

        deleteButton.addActionListener(e -> deleteRecord());

        backButton.addActionListener(e -> {
            dispose();
        });

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void addRecord() {

        JTextField[] fields = new JTextField[columns.length];

        JPanel panel = new JPanel(new GridLayout(columns.length, 2, 5, 5));

        for (int i = 0; i < columns.length; i++) {

            panel.add(new JLabel(columns[i] + ":"));

            fields[i] = new JTextField();
            panel.add(fields[i]);
        }

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Add New Record",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            String[] row = new String[columns.length];

            for (int i = 0; i < columns.length; i++) {
                row[i] = fields[i].getText();
            }

            model.addRow(row);
        }
    }

    private void deleteRecord() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow != -1) {

            model.removeRow(selectedRow);

            JOptionPane.showMessageDialog(this,
                    "Record Deleted Successfully!");

        } else {

            JOptionPane.showMessageDialog(this,
                    "Please Select a Row!");
        }
    }
}