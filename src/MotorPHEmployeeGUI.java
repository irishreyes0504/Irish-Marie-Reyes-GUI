import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MotorPHEmployeeGUI extends JFrame {

    private final JTextField employeeNumberField;
    private final JTextField employeeNameField;
    private final JTextField payCoverageField;

    private final JButton submitButton;
    private final JButton clearButton;
    private final JButton exitButton;

    public MotorPHEmployeeGUI() {
        setTitle("MotorPH Employee App");
        setSize(500, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("MotorPH Employee Information", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Employee Number
        JLabel employeeNumberLabel = new JLabel("Employee Number:");
        employeeNumberField = new JTextField(20);
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(employeeNumberLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(employeeNumberField, gbc);

        // Employee Name
        JLabel employeeNameLabel = new JLabel("Employee Name:");
        employeeNameField = new JTextField(20);
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(employeeNameLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(employeeNameField, gbc);

        // Pay Coverage
        JLabel payCoverageLabel = new JLabel("Pay Coverage:");
        payCoverageField = new JTextField(20);
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(payCoverageLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(payCoverageField, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        submitButton = new JButton("Submit");
        clearButton = new JButton("Clear");
        exitButton = new JButton("Exit");
        buttonPanel.add(submitButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Actions
        submitButton.addActionListener(this::submitEmployeeData);
        clearButton.addActionListener(this::clearFields);
        exitButton.addActionListener(e -> System.exit(0));
    }

    private void submitEmployeeData(ActionEvent e) {
        String employeeNumber = employeeNumberField.getText().trim();
        String employeeName = employeeNameField.getText().trim();
        String payCoverage = payCoverageField.getText().trim();

        if (employeeNumber.isEmpty() || employeeName.isEmpty() || payCoverage.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!PayrollValidator.isValidEmployeeNumber(employeeNumber)) {
            JOptionPane.showMessageDialog(this, "Employee Number must contain digits only.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!PayrollValidator.isValidPayCoverage(payCoverage)) {
            JOptionPane.showMessageDialog(this, "Pay Coverage must follow format: May 1, 2026 - May 30, 2026", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Employee emp = new Employee(employeeNumber, employeeName, payCoverage);

        JOptionPane.showMessageDialog(this,
                "Employee Information Submitted Successfully!\n\n" +
                "Employee Number: " + emp.getEmployeeNumber() + "\n" +
                "Employee Name: " + emp.getEmployeeName() + "\n" +
                "Pay Coverage: " + emp.getPayCoverage(),
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void clearFields(ActionEvent e) {
        employeeNumberField.setText("");
        employeeNameField.setText("");
        payCoverageField.setText("");
        employeeNumberField.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MotorPHEmployeeGUI().setVisible(true));
    }
}
