package view;

import controller.ShelterController;
import model.Citizen;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class RegistrationPanel extends JPanel {
    private ShelterController controller;
    private JTable table;
    private DefaultTableModel model;
    private JTextField nameField, ageField, idField;
    private JComboBox<String> healthBox;

    public RegistrationPanel(ShelterController controller) {
        this.controller = controller;
        setLayout(new BorderLayout());

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));

        inputPanel.setBorder(BorderFactory.createTitledBorder("Register New Citizen"));

        idField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();
        healthBox = new JComboBox<>(new String[] { "ปกติ", "ไม่แข็งแรง" });
        // typeBox removed as it is auto-calculated

        inputPanel.add(new JLabel("ID:"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("ชื่อ:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("อายุ:"));
        inputPanel.add(ageField);
        inputPanel.add(new JLabel("สภาวะสุขภาพ:"));
        inputPanel.add(healthBox);
        // inputPanel.add(new JLabel("Type:")); // Removed
        // inputPanel.add(typeBox); // Removed

        JButton addButton = new JButton("ลงทะเบียน");
        addButton.addActionListener(e -> registerCitizen());
        inputPanel.add(new JLabel()); // Spacer
        inputPanel.add(addButton);

        add(inputPanel, BorderLayout.NORTH);

        // Table Panel
        String[] columnNames = { "ID", "ชื่อ", "อายุ", "สภาวะสุขภาพ", "วันที่ลงทะเบียน", "ประเภท" };
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        refresh();
    }

    private void registerCitizen() {
        try {
            String id = idField.getText();
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String health = (String) healthBox.getSelectedItem();

            // Auto-calculate Type (คำนวณประเภทประชากรโดยอัตโนมัติ)
            // ถ้าอายุ <= 15 หรือ >= 60 ให้เป็น "กลุ่มเสี่ยง", นอกนั้นเป็น "ทั่วไป"
            String type = "ทั่วไป";
            if (age <= 15 || age >= 60) {
                type = "กลุ่มเสี่ยง";
            }

            LocalDate date = LocalDate.now();

            if (id.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "กรุณากรอกข้อมูลให้ครบทุกช่อง");
                return;
            }

            Citizen newCitizen = new Citizen(id, name, age, health, date, type);
            if (controller.addCitizen(newCitizen)) {
                // Clear inputs
                idField.setText("");
                nameField.setText("");
                ageField.setText("");

                refresh();
                JOptionPane.showMessageDialog(this, "ลงทะเบียนสำเร็จ!");
            } else {
                JOptionPane.showMessageDialog(this, "Error: ID นี้เคยลงทะเบียนแล้ว");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "กรุณากรอกอายุให้ถูกต้อง");
        }
    }

    public void refresh() {
        model.setRowCount(0);
        List<Citizen> citizens = new ArrayList<>(controller.getCitizens());

        // Sort: "กลุ่มเสี่ยง" -> "VIP" -> "ทั่วไป", then by ID
        Collections.sort(citizens, new Comparator<Citizen>() {
            @Override
            public int compare(Citizen c1, Citizen c2) {
                int p1 = getPriority(c1.getType());
                int p2 = getPriority(c2.getType());

                // เปรียบเทียบความสำคัญก่อน
                if (p1 != p2) {
                    return Integer.compare(p1, p2);
                }

                // ถ้าความสำคัญเท่ากัน, เรียงตาม ID
                return c1.getId().compareTo(c2.getId());
            }

            // กำหนดค่าความสำคัญ
            // 1: กลุ่มเสี่ยง - สูงสุด
            // 2: VIP
            // 3: ทั่วไป
            private int getPriority(String type) {
                if (type == null)
                    return 4;
                if (type.equals("กลุ่มเสี่ยง"))
                    return 1;
                if (type.equalsIgnoreCase("VIP"))
                    return 2;
                if (type.equals("ทั่วไป"))
                    return 3;
                return 4;
            }
        });

        for (Citizen c : citizens) {
            model.addRow(new Object[] {
                    c.getId(),
                    c.getName(),
                    c.getAge(),
                    c.getHealthStatus(),
                    c.getRegistrationDate(),
                    c.getType()
            });
        }
    }
}
