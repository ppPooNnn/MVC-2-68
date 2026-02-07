package view;

import controller.ShelterController;
import model.Shelter;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AllocationPanel extends JPanel {
    private ShelterController controller;
    private JTable table;
    private DefaultTableModel model;

    public AllocationPanel(ShelterController controller) {
        this.controller = controller;
        setLayout(new BorderLayout());

        String[] columnNames = { "รหัสศูนย์พักพิง", "ชื่อศูนย์พักพิง", "ความจุ", "จำนวนผู้เข้าพัก", "ระดับความเสี่ยง" };
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // ปุ่มสำหรับเริ่มการ allocate
        JButton allocateButton = new JButton("จัดสรรที่พัก (Allocate)");
        allocateButton.addActionListener(e -> {
            controller.autoAssign();
            refresh();
            JOptionPane.showMessageDialog(this, "จัดสรรที่พักเรียบร้อยแล้ว!");
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(allocateButton);
        add(buttonPanel, BorderLayout.SOUTH);

        refresh();
    }

    public void refresh() {
        model.setRowCount(0);
        for (Shelter s : controller.getShelters()) {
            long occupancy = controller.getOccupancy(s.getId());
            model.addRow(new Object[] {
                    s.getId(),
                    s.getName(),
                    s.getCapacity(),
                    occupancy,
                    s.getRiskLevel()
            });
        }
    }
}
