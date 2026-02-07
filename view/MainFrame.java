package view;

import controller.ShelterController;

import javax.swing.*;

public class MainFrame extends JFrame {
    private ShelterController controller;
    private RegistrationPanel registrationPanel;
    private AllocationPanel allocationPanel;
    private ReportPanel reportPanel;

    public MainFrame() {
        controller = new ShelterController();

        setTitle("Shelter Assignment System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        registrationPanel = new RegistrationPanel(controller);
        allocationPanel = new AllocationPanel(controller);
        reportPanel = new ReportPanel(controller);

        tabbedPane.addTab("Registration", registrationPanel);
        tabbedPane.addTab("Allocation", allocationPanel);
        tabbedPane.addTab("Report", reportPanel);

        // เพ่ิม listener เพื่อ refresh ข้อมูลเมื่อเปลี่ยนแท็บ
        tabbedPane.addChangeListener(e -> {
            registrationPanel.refresh();
            allocationPanel.refresh();
            reportPanel.refresh();
        });

        add(tabbedPane);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}
