
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LeavePanel extends JPanel {

    private LeaveManager leaveManager;
    private EmployeeManager employeeManager;

    private JTextField requestIdField;
    private JTextField employeeIdField;
    private JTextField leaveTypeField;
    private JTextField startDateField;
    private JTextField endDateField;
    private JTextField daysField;

    private JTable leaveTable;
    private DefaultTableModel tableModel;

    public LeavePanel(LeaveManager leaveManager,
                      EmployeeManager employeeManager) {

        this.leaveManager = leaveManager;
        this.employeeManager = employeeManager;

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Leave Management");
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));

        requestIdField = new JTextField();
        employeeIdField = new JTextField();
        leaveTypeField = new JTextField();
        startDateField = new JTextField();
        endDateField = new JTextField();
        daysField = new JTextField();

        formPanel.add(new JLabel("Request ID:"));
        formPanel.add(requestIdField);

        formPanel.add(new JLabel("Employee ID:"));
        formPanel.add(employeeIdField);

        formPanel.add(new JLabel("Leave Type:"));
        formPanel.add(leaveTypeField);

        formPanel.add(new JLabel("Start Date:"));
        formPanel.add(startDateField);

        formPanel.add(new JLabel("End Date:"));
        formPanel.add(endDateField);

        formPanel.add(new JLabel("Number of Days:"));
        formPanel.add(daysField);

        JButton submitButton = new JButton("Submit Request");
        JButton approveButton = new JButton("Approve");
        JButton rejectButton = new JButton("Reject");
        JButton refreshButton = new JButton("Refresh");
        JButton summaryButton = new JButton("Leave Summary");
        JButton balanceButton = new JButton("Check Balance");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(submitButton);
        buttonPanel.add(approveButton);
        buttonPanel.add(rejectButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(summaryButton);
        buttonPanel.add(balanceButton);

        tableModel = new DefaultTableModel(
                new String[]{"Request ID", "Employee ID",
                    "Leave Type", "Start Date", "End Date",
                    "Days", "Status"}, 0);

        leaveTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(leaveTable);

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));

        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        submitButton.addActionListener(e -> submitRequest());
        approveButton.addActionListener(e -> approveRequest());
        rejectButton.addActionListener(e -> rejectRequest());
        refreshButton.addActionListener(e -> refreshTable());
        summaryButton.addActionListener(e -> showSummary());
        balanceButton.addActionListener(e -> checkBalance());

        refreshTable();
    }

    private void submitRequest() {

        try {

            String requestId = requestIdField.getText().trim();
            String employeeId = employeeIdField.getText().trim();
            String leaveType = leaveTypeField.getText().trim();
            String startDate = startDateField.getText().trim();
            String endDate = endDateField.getText().trim();

            int days = Integer.parseInt(daysField.getText().trim());

            if (requestId.isEmpty() || employeeId.isEmpty()
                    || leaveType.isEmpty() || startDate.isEmpty()
                    || endDate.isEmpty() || days <= 0) {

                JOptionPane.showMessageDialog(this,
                        "Please complete all fields correctly.");

                return;
            }

            LeaveRequest request = new LeaveRequest(
                    requestId,
                    employeeId,
                    leaveType,
                    startDate,
                    endDate,
                    days,
                    "PENDING"
            );

            if (leaveManager.submitLeaveRequest(request)) {

                JOptionPane.showMessageDialog(this,
                        "Leave request submitted successfully!");

                refreshTable();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Request failed. Check the employee ID, "
                        + "request ID, and available leave credits.");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Number of days must be a valid number.");
        }
    }

    private void approveRequest() {

        String requestId = getSelectedRequestId();

        if (requestId == null) {
            return;
        }

        if (leaveManager.approveLeaveRequest(requestId)) {

            JOptionPane.showMessageDialog(this,
                    "Leave request approved!");

            refreshTable();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Unable to approve request. "
                    + "Check its status and leave balance.");
        }
    }

    private void rejectRequest() {

        String requestId = getSelectedRequestId();

        if (requestId == null) {
            return;
        }

        if (leaveManager.rejectLeaveRequest(requestId)) {

            JOptionPane.showMessageDialog(this,
                    "Leave request rejected!");

            refreshTable();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Unable to reject request.");
        }
    }

    private String getSelectedRequestId() {

        int row = leaveTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(this,
                    "Please select a leave request first.");

            return null;
        }

        return tableModel.getValueAt(row, 0).toString();
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (LeaveRequest request :
                leaveManager.getAllLeaveRequests()) {

            tableModel.addRow(new Object[]{
                request.getRequestId(),
                request.getEmployeeId(),
                request.getLeaveType(),
                request.getStartDate(),
                request.getEndDate(),
                request.getNumberOfDays(),
                request.getRequestStatus()
            });
        }
    }

    private void showSummary() {

        JOptionPane.showMessageDialog(this,
                leaveManager.generateLeaveSummary(),
                "Leave Summary",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void checkBalance() {

        String id = employeeIdField.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Enter an Employee ID first.");

            return;
        }

        Employee employee = employeeManager.searchEmployeeById(id);

        if (employee == null) {

            JOptionPane.showMessageDialog(this,
                    "Employee not found.");

            return;
        }

        int balance = leaveManager.calculateLeaveBalance(employee);

        JOptionPane.showMessageDialog(this,
                "Employee: " + employee.getEmployeeName()
                + "\nTotal Leave Credits: "
                + employee.getTotalLeaveCredits()
                + "\nUsed Leave Credits: "
                + employee.getUsedLeaveCredits()
                + "\nRemaining Leave Credits: " + balance);
    }

    private void clearFields() {

        requestIdField.setText("");
        employeeIdField.setText("");
        leaveTypeField.setText("");
        startDateField.setText("");
        endDateField.setText("");
        daysField.setText("");
    }
}

