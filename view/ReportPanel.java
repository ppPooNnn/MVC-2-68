package view;

import controller.ShelterController;
import model.Assignment;
import model.Citizen;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ReportPanel extends JPanel {
    private ShelterController controller;
    private JTable table;
    private DefaultTableModel model;

    public ReportPanel(ShelterController controller) {
        this.controller = controller;
        setLayout(new BorderLayout());

        String[] columnNames = { "Citizen ID", "Name", "Assigned Shelter", "Status" };
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        refresh();
    }

    public void refresh() {
        model.setRowCount(0);
        for (Citizen c : controller.getCitizens()) {
            Assignment assignment = controller.getAssignment(c.getId());
            String shelterName = "N/A";
            String status = "Unallocated";

            if (assignment != null) {
                // Find shelter name
                shelterName = controller.getShelters().stream()
                        .filter(s -> s.getId().equals(assignment.getShelterId()))
                        .findFirst()
                        .map(s -> s.getName())
                        .orElse("Unknown");
                status = "Allocated";
            }

            // เพิ่มแถวลงในตาราง
            model.addRow(new Object[] {
                    c.getId(),
                    c.getName(),
                    shelterName,
                    status
            });
        }
    }
}
