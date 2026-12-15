
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AttendancePanel extends JPanel {

    private AttendanceManager attendanceManager;

    private JTextField attendanceIdField;
    private JTextField employeeIdField;
    private JTextField dateField;
    private JTextField timeInField;
    private JTextField timeOutField;

    private JTable attendanceTable;
    private DefaultTableModel tableModel;

    public AttendancePanel(AttendanceManager attendanceManager) {

        this.attendanceManager = attendanceManager;

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Attendance Management");
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));

        attendanceIdField = new JTextField();
        employeeIdField = new JTextField();
        dateField = new JTextField();
        timeInField = new JTextField();
        timeOutField = new JTextField();

        formPanel.add(new JLabel("Attendance ID:"));
        formPanel.add(attendanceIdField);

        formPanel.add(new JLabel("Employee ID:"));
        formPanel.add(employeeIdField);

        formPanel.add(new JLabel("Date:"));
        formPanel.add(dateField);

        formPanel.add(new JLabel("Time In:"));
        formPanel.add(timeInField);

        formPanel.add(new JLabel("Time Out:"));
        formPanel.add(timeOutField);

        JButton recordButton = new JButton("Record Attendance");
        JButton searchButton = new JButton("Search Employee");
        JButton refreshButton = new JButton("Refresh");
        JButton summaryButton = new JButton("Attendance Summary");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(recordButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(summaryButton);

        tableModel = new DefaultTableModel(
                new String[]{"Attendance ID", "Employee ID",
                    "Date", "Time In", "Time Out"}, 0);

        attendanceTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(attendanceTable);

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));

        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        recordButton.addActionListener(e -> recordAttendance());
        searchButton.addActionListener(e -> searchAttendance());
        refreshButton.addActionListener(e -> refreshTable());
        summaryButton.addActionListener(e -> showSummary());

        refreshTable();
    }

    private void recordAttendance() {

        String id = attendanceIdField.getText().trim();
        String employeeId = employeeIdField.getText().trim();
        String date = dateField.getText().trim();
        String timeIn = timeInField.getText().trim();
        String timeOut = timeOutField.getText().trim();

        Attendance attendance = new Attendance(
                id, employeeId, date, timeIn, timeOut);

        if (attendanceManager.recordAttendance(attendance)) {

            JOptionPane.showMessageDialog(this,
                    "Attendance recorded successfully!");

            refreshTable();
            clearFields();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Invalid information or duplicate Attendance ID.");
        }
    }

    private void searchAttendance() {

        String employeeId = employeeIdField.getText().trim();

        if (employeeId.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter an Employee ID.");
            return;
        }

        tableModel.setRowCount(0);

        for (Attendance attendance :
                attendanceManager.searchAttendanceByEmployeeId(employeeId)) {

            addAttendanceRow(attendance);
        }

        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "No attendance records found.");
        }
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Attendance attendance :
                attendanceManager.getAllAttendance()) {

            addAttendanceRow(attendance);
        }
    }

    private void addAttendanceRow(Attendance attendance) {

        tableModel.addRow(new Object[]{
            attendance.getAttendanceId(),
            attendance.getEmployeeId(),
            attendance.getAttendanceDate(),
            attendance.getTimeIn(),
            attendance.getTimeOut()
        });
    }

    private void showSummary() {

        JOptionPane.showMessageDialog(this,
                attendanceManager.generateAttendanceSummary(),
                "Attendance Summary",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void clearFields() {

        attendanceIdField.setText("");
        employeeIdField.setText("");
        dateField.setText("");
        timeInField.setText("");
        timeOutField.setText("");
    }
}

