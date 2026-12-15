
import javax.swing.*;

public class MainDashboardGUI extends JFrame {

    public MainDashboardGUI(EmployeeManager employeeManager,
                            AttendanceManager attendanceManager,
                            LeaveManager leaveManager) {

        setTitle("Employee Leave and Attendance Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Employees",
                new EmployeePanel(employeeManager));

        tabs.addTab("Attendance",
                new AttendancePanel(attendanceManager));

        tabs.addTab("Leave Requests",
                new LeavePanel(leaveManager, employeeManager));

        add(tabs);

        setVisible(true);
    }
}
