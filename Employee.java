public class Employee {

    private String employeeId;
    private String employeeName;
    private String department;
    private String position;
    private int totalLeaveCredits;
    private int usedLeaveCredits;

    public Employee() {
    }

    public Employee(String employeeId, String employeeName,
                    String department, String position,
                    int totalLeaveCredits, int usedLeaveCredits) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.position = position;
        this.totalLeaveCredits = totalLeaveCredits;
        this.usedLeaveCredits = usedLeaveCredits;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public int getTotalLeaveCredits() {
        return totalLeaveCredits;
    }

    public void setTotalLeaveCredits(int totalLeaveCredits) {
        this.totalLeaveCredits = totalLeaveCredits;
    }

    public int getUsedLeaveCredits() {
        return usedLeaveCredits;
    }

    public void setUsedLeaveCredits(int usedLeaveCredits) {
        this.usedLeaveCredits = usedLeaveCredits;
    }
}