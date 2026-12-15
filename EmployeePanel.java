
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EmployeePanel extends JPanel {

    private EmployeeManager employeeManager;

    private JTextField idField;
    private JTextField nameField;
    private JTextField departmentField;
    private JTextField positionField;
    private JTextField totalLeaveField;
    private JTextField usedLeaveField;

    private JTable employeeTable;
    private DefaultTableModel tableModel;

    public EmployeePanel(EmployeeManager employeeManager) {

        this.employeeManager = employeeManager;

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Employee Management");
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));

        idField = new JTextField();
        nameField = new JTextField();
        departmentField = new JTextField();
        positionField = new JTextField();
        totalLeaveField = new JTextField();
        usedLeaveField = new JTextField();

        formPanel.add(new JLabel("Employee ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Employee Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Department:"));
        formPanel.add(departmentField);

        formPanel.add(new JLabel("Position:"));
        formPanel.add(positionField);

        formPanel.add(new JLabel("Total Leave Credits:"));
        formPanel.add(totalLeaveField);

        formPanel.add(new JLabel("Used Leave Credits:"));
        formPanel.add(usedLeaveField);

        JButton addButton = new JButton("Add Employee");
        JButton updateButton = new JButton("Update Employee");
        JButton searchButton = new JButton("Search");
        JButton refreshButton = new JButton("Refresh");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(refreshButton);

        tableModel = new DefaultTableModel(
                new String[]{"ID", "Name", "Department",
                    "Position", "Total Leave", "Used Leave"}, 0);

        employeeTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(employeeTable);

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        addButton.addActionListener(e -> addEmployee());
        updateButton.addActionListener(e -> updateEmployee());
        searchButton.addActionListener(e -> searchEmployee());
        refreshButton.addActionListener(e -> refreshTable());

        employeeTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedEmployee();
            }
        });

        refreshTable();
    }

    private void addEmployee() {

        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String department = departmentField.getText().trim();
            String position = positionField.getText().trim();

            int totalLeave = Integer.parseInt(
                    totalLeaveField.getText().trim());

            int usedLeave = Integer.parseInt(
                    usedLeaveField.getText().trim());

            if (id.isEmpty() || name.isEmpty()
                    || department.isEmpty() || position.isEmpty()
                    || totalLeave < 0 || usedLeave < 0
                    || usedLeave > totalLeave) {

                JOptionPane.showMessageDialog(this,
                        "Please enter valid employee information.");

                return;
            }

            Employee employee = new Employee(
                    id, name, department, position,
                    totalLeave, usedLeave);

            if (employeeManager.addEmployee(employee)) {

                JOptionPane.showMessageDialog(this,
                        "Employee added successfully!");

                refreshTable();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Employee ID already exists or is invalid.");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Leave credits must be valid numbers.");
        }
    }

    private void updateEmployee() {

        try {
            String id = idField.getText().trim();

            Employee updated = new Employee(
                    id,
                    nameField.getText().trim(),
                    departmentField.getText().trim(),
                    positionField.getText().trim(),
                    Integer.parseInt(totalLeaveField.getText().trim()),
                    Integer.parseInt(usedLeaveField.getText().trim())
            );

            if (id.isEmpty()
                    || updated.getEmployeeName().isEmpty()
                    || updated.getDepartment().isEmpty()
                    || updated.getPosition().isEmpty()
                    || updated.getTotalLeaveCredits() < 0
                    || updated.getUsedLeaveCredits() < 0
                    || updated.getUsedLeaveCredits()
                       > updated.getTotalLeaveCredits()) {

                JOptionPane.showMessageDialog(this,
                        "Please enter valid employee information.");
                return;
            }

            if (employeeManager.updateEmployee(id, updated)) {

                JOptionPane.showMessageDialog(this,
                        "Employee updated successfully!");

                refreshTable();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Employee not found.");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter valid leave credits.");
        }
    }

    private void searchEmployee() {

        String id = idField.getText().trim();

        Employee employee = employeeManager.searchEmployeeById(id);

        if (employee != null) {

            tableModel.setRowCount(0);

            tableModel.addRow(new Object[]{
                employee.getEmployeeId(),
                employee.getEmployeeName(),
                employee.getDepartment(),
                employee.getPosition(),
                employee.getTotalLeaveCredits(),
                employee.getUsedLeaveCredits()
            });

        } else {

            JOptionPane.showMessageDialog(this,
                    "Employee not found.");
        }
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Employee employee :
                employeeManager.getAllEmployees()) {

            tableModel.addRow(new Object[]{
                employee.getEmployeeId(),
                employee.getEmployeeName(),
                employee.getDepartment(),
                employee.getPosition(),
                employee.getTotalLeaveCredits(),
                employee.getUsedLeaveCredits()
            });
        }
    }

    private void loadSelectedEmployee() {

        int row = employeeTable.getSelectedRow();

        if (row >= 0) {

            idField.setText(tableModel.getValueAt(row, 0).toString());
            nameField.setText(tableModel.getValueAt(row, 1).toString());
            departmentField.setText(tableModel.getValueAt(row, 2).toString());
            positionField.setText(tableModel.getValueAt(row, 3).toString());
            totalLeaveField.setText(tableModel.getValueAt(row, 4).toString());
            usedLeaveField.setText(tableModel.getValueAt(row, 5).toString());
        }
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        departmentField.setText("");
        positionField.setText("");
        totalLeaveField.setText("");
        usedLeaveField.setText("");
    }
}

