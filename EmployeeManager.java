import java.util.*;

   public class EmployeeManager {
   
      private List<Employee> employeeList;
      
      public EmployeeManager() {
         this.employeeList = new ArrayList<>();
      }
      
      public boolean addEmployee(Employee e) {
         if(e == null || e.getEmployeeId() == null || checkDuplicateEmployeeId(e.getEmployeeId())){
            return false;
         }else{
            employeeList.add(e);
            return true;
         }
         
      }
      
      public Employee searchEmployeeById(String id) {
         for(Employee emp : employeeList) {
            if(emp.getEmployeeId().equalsIgnoreCase(id)) {
               return emp;
            }
         }
         return null;
      }
      
      public boolean updateEmployee(String id, Employee updatedEmployee) {
         if(id == null || updatedEmployee == null) {
            return false;
         }
         for(int i = 0; i < employeeList.size(); i++) {
            if (employeeList.get(i).getEmployeeId().equalsIgnoreCase(id.trim())) {
                updatedEmployee.setEmployeeId(id.trim());
                employeeList.set(i, updatedEmployee);
                return true;
              }
          }
          return false;
        }
      
      public List<Employee> getAllEmployees() {
         return new ArrayList<>(employeeList);
      }
      
      public boolean checkDuplicateEmployeeId(String id) {
         return searchEmployeeById(id) != null;
      }
 }
