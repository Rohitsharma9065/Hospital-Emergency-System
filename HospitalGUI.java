import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HospitalGUI extends JFrame {

    HospitalManager hm = new HospitalManager();

    JTextField idField, nameField, ageField;
    JComboBox<String> priorityBox;

    DefaultTableModel model;
    JTable table;

    public HospitalGUI() {

        setTitle("Hospital Emergency Queue System");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel heading = new JLabel(
            "HOSPITAL EMERGENCY QUEUE SYSTEM",
            JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        panel.add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));

        idField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();

        priorityBox = new JComboBox<>(
            new String[]{"High", "Medium", "Low"}
        );

        form.add(new JLabel("Patient ID:"));
        form.add(idField);

        form.add(new JLabel("Patient Name:"));
        form.add(nameField);

        form.add(new JLabel("Patient Age:"));
        form.add(ageField);

        form.add(new JLabel("Priority:"));
        form.add(priorityBox);

        JButton addButton = new JButton("Add Patient");
        JButton searchButton = new JButton("Search Patient");

        form.add(addButton);
        form.add(searchButton);

        String[] columns = {
            "ID", "Name", "Age", "Priority", "Status"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.add(form, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        panel.add(centerPanel, BorderLayout.CENTER);

        JPanel bottom = new JPanel();

        JButton treatButton = new JButton("Treat Next Patient");
        JButton refreshButton = new JButton("Refresh Records");

        bottom.add(treatButton);
        bottom.add(refreshButton);

        panel.add(bottom, BorderLayout.SOUTH);

        add(panel);

        addButton.addActionListener(e -> addPatient());

        searchButton.addActionListener(e -> searchPatient());

        treatButton.addActionListener(e -> treatPatient());

        refreshButton.addActionListener(e -> refreshTable());

        setVisible(true);
    }

    void addPatient() {

        try {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText());

            int priority = priorityBox.getSelectedIndex() + 1;

            if (name.isEmpty() || age <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Enter valid patient details!"
                );
                return;
            }

            int oldSize = hm.allPatients.size();

            hm.addPatient(id, name, age, priority);

            if (hm.allPatients.size() > oldSize) {
                JOptionPane.showMessageDialog(
                    this, "Patient Added Successfully!"
                );

                idField.setText("");
                nameField.setText("");
                ageField.setText("");

                refreshTable();
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this, "Please enter valid ID and Age!"
            );
        }
    }

    void searchPatient() {

        String input = JOptionPane.showInputDialog(
            this, "Enter Patient ID:"
        );

        if (input == null || input.trim().isEmpty()) {
            return;
        }

        try {
            int id = Integer.parseInt(input);

            for (Patient p : hm.allPatients) {

                if (p.id == id) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Patient Found!\nName: " + p.name +
                        "\nAge: " + p.age +
                        "\nPriority: " + p.priority +
                        "\nStatus: " + p.status
                    );

                    return;
                }
            }

            JOptionPane.showMessageDialog(
                this, "Patient Not Found!"
            );

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this, "Enter a valid ID!"
            );
        }
    }

    void treatPatient() {

        if (hm.waitingQueue.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "No patients waiting!"
            );
            return;
        }

        Patient p = hm.waitingQueue.peek();

        JOptionPane.showMessageDialog(
            this, "Now attending: " + p.name
        );

        hm.treatNextPatient();

        refreshTable();
    }

    void refreshTable() {

        model.setRowCount(0);

        for (Patient p : hm.allPatients) {

            String priorityName;

            if (p.priority == 1)
                priorityName = "High";
            else if (p.priority == 2)
                priorityName = "Medium";
            else
                priorityName = "Low";

            model.addRow(new Object[]{
                p.id,
                p.name,
                p.age,
                priorityName,
                p.status
            });
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new HospitalGUI();
        });
    }
}
    

