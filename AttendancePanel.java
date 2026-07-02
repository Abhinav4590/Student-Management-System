package SchoolManagementSystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AttendancePanel extends JFrame {

    private JTextField txtId;
    private JTextField txtName;

    private JComboBox<String> cmbStatus;

    private RoundedButton btnMark;
    private RoundedButton btnClear;

    private JTable table;
    private DefaultTableModel model;

    public AttendancePanel() {

        setTitle("Attendance Management");
        setSize(760, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(UITheme.PINK_BG);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setOpaque(false);
        root.setBorder(new EmptyBorder(16, 16, 16, 16));

        RoundedPanel formPanel = new RoundedPanel(new GridBagLayout(), 18, UITheme.CARD_BG);
        formPanel.setRoundedBorder(UITheme.CARD_BORDER, 1);
        formPanel.setBorder(new EmptyBorder(14, 18, 14, 18));

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6, 6, 6, 6);
        gc.fill = GridBagConstraints.HORIZONTAL;

        JLabel header = new JLabel("Mark Attendance");
        header.setIcon(IconFactory.calendar(18, UITheme.PINK_PRIMARY_DARK));
        header.setIconTextGap(8);
        header.setFont(UITheme.FONT_SUBTITLE);
        header.setForeground(UITheme.PINK_PRIMARY_DARK);

        gc.gridx = 0;
        gc.gridy = 0;
        gc.gridwidth = 2;
        gc.anchor = GridBagConstraints.WEST;
        formPanel.add(header, gc);
        gc.gridwidth = 1;

        txtId = new JTextField();
        txtName = new JTextField();

        cmbStatus = new JComboBox<>();
        cmbStatus.addItem("Present");
        cmbStatus.addItem("Absent");
        cmbStatus.addItem("Leave");

        styleField(txtId);
        styleField(txtName);
        styleCombo(cmbStatus);

        addRow(formPanel, gc, 1, "Student ID", txtId);
        addRow(formPanel, gc, 2, "Student Name", txtName);
        addRow(formPanel, gc, 3, "Status", cmbStatus);

        btnMark = new RoundedButton("Mark Attendance", UITheme.GREEN);
        btnMark.setIcon(IconFactory.plus(16, UITheme.contrastColor(UITheme.GREEN)));
        btnMark.setIconTextGap(6);

        btnClear = new RoundedButton("Clear", UITheme.AMBER);
        btnClear.setIcon(IconFactory.close(14, UITheme.contrastColor(UITheme.AMBER)));
        btnClear.setIconTextGap(6);

        JPanel buttonRow = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonRow.setOpaque(false);
        buttonRow.add(btnMark);
        buttonRow.add(btnClear);

        gc.gridx = 0;
        gc.gridy = 4;
        gc.gridwidth = 2;
        gc.insets = new Insets(14, 6, 6, 6);
        formPanel.add(buttonRow, gc);

        root.add(formPanel, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new Object[]{
                        "Student ID",
                        "Student Name",
                        "Status"
                }, 0);

        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(UITheme.FONT_FIELD);
        table.getTableHeader().setFont(UITheme.FONT_LABEL);
        table.getTableHeader().setBackground(UITheme.PINK_BG_2);
        table.getTableHeader().setForeground(UITheme.PINK_PRIMARY_DARK);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(null);

        RoundedPanel tableCard = new RoundedPanel(new BorderLayout(), 18, UITheme.CARD_BG);
        tableCard.setRoundedBorder(UITheme.CARD_BORDER, 1);
        tableCard.setBorder(new EmptyBorder(10, 10, 10, 10));
        tableCard.add(scrollPane, BorderLayout.CENTER);

        root.add(tableCard, BorderLayout.CENTER);

        add(root, BorderLayout.CENTER);

        btnMark.addActionListener(e -> {

            String id = txtId.getText().trim();
            String name = txtName.getText().trim();
            String status = cmbStatus.getSelectedItem().toString();

            if (id.isEmpty() || name.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields."
                );

                return;

            }

            model.addRow(new Object[]{
                    id,
                    name,
                    status
            });

            clearFields();

        });

        btnClear.addActionListener(e -> clearFields());

    }

    private void styleField(JTextField field) {
        field.setFont(UITheme.FONT_FIELD);
        field.setPreferredSize(new Dimension(100, 32));
        field.setBackground(UITheme.FIELD_BG);
        field.setForeground(UITheme.TEXT_DARK);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.CARD_BORDER, 1, true),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)));
    }

    private void styleCombo(JComboBox<String> combo) {
        combo.setFont(UITheme.FONT_FIELD);
        combo.setPreferredSize(new Dimension(100, 32));
        combo.setBackground(UITheme.FIELD_BG);
        combo.setForeground(UITheme.TEXT_DARK);
    }

    private void addRow(JPanel panel, GridBagConstraints gc, int row, String label, JComponent field) {

        JLabel lbl = new JLabel(label);
        lbl.setFont(UITheme.FONT_LABEL);

        gc.gridx = 0;
        gc.gridy = row;
        gc.weightx = 0;
        panel.add(lbl, gc);

        gc.gridx = 1;
        gc.weightx = 1;
        panel.add(field, gc);

    }

    private void clearFields() {

        txtId.setText("");
        txtName.setText("");
        cmbStatus.setSelectedIndex(0);

    }

}
