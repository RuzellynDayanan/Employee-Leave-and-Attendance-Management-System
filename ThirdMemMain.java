import javax.swing.*;

public class ThirdMemMain extends JFrame {

    public ThirdMemMain() {

        setTitle("Employee Leave and Attendance Management System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create managers
        EmployeeManager employeeManager = new EmployeeManager();
        AttendanceManager attendanceManager = new AttendanceManager();
        LeaveManager leaveManager = new LeaveManager(employeeManager);

        // Create tabbed panels
        JTabbedPane tabs = new JTabbedPane();

        EmployeePanel employeePanel =
                new EmployeePanel(employeeManager);

        AttendancePanel attendancePanel =
                new AttendancePanel(attendanceManager);

        LeavePanel leavePanel =
                new LeavePanel(leaveManager, employeeManager);

        // Add panels to tabs
        tabs.addTab("Employees", employeePanel);
        tabs.addTab("Attendance", attendancePanel);
        tabs.addTab("Leave Management", leavePanel);

        add(tabs);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new ThirdMemMain();
        });

    }
}
