import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {

    private List<Employee> employees;

    public EmployeeManager() {
        this.employees = new ArrayList<>();
    }

    public boolean addEmployee(Employee employee) {
        if (findEmployeeById(employee.getEmployeeId()) != null) {
            return false; 
        }
        employees.add(employee);
        return true;
    }

    public Employee findEmployeeById(String employeeId) {
        for (Employee emp : employees) {
            if (emp.getEmployeeId().equalsIgnoreCase(employeeId)) {
                return emp;
            }
        }
        return null;
    }

    public boolean updateEmployee(Employee updatedEmployee) {
        Employee existing = findEmployeeById(updatedEmployee.getEmployeeId());
        if (existing != null) {
            existing.setEmployeeName(updatedEmployee.getEmployeeName());
            existing.setDepartment(updatedEmployee.getDepartment());
            existing.setPosition(updatedEmployee.getPosition());
            existing.setTotalLeaveCredits(updatedEmployee.getTotalLeaveCredits());
            existing.setUsedLeaveCredits(updatedEmployee.getUsedLeaveCredits());
            return true;
        }
        return false;
    }

    public boolean deleteEmployee(String employeeId) {
        Employee existing = findEmployeeById(employeeId);
        if (existing != null) {
            employees.remove(existing);
            return true;
        }
        return false;
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }
}
