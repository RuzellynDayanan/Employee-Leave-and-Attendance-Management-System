import java.util.*;

   public class LeaveManager {
   
       private EmployeeManager employeeManager;
       private ArrayList<LeaveRequest> leaveRequestList;
       
       public LeaveManager() {
         this.leaveRequestList = new ArrayList<>();
       }
       
       public LeaveManager(EmployeeManager employeeManager) {
        this.leaveRequestList = new ArrayList<>();
        this.employeeManager = employeeManager;
       }
       
       public boolean submitLeaveRequest(LeaveRequest lr) {
         if (lr == null) {
            return false;
       }
         if (lr.getRequestId() == null || lr.getRequestId().trim().isEmpty() ||
            lr.getEmployeeId() == null || lr.getEmployeeId().trim().isEmpty() ||
            lr.getLeaveType() == null || lr.getLeaveType().trim().isEmpty() ||
            lr.getStartDate() == null || lr.getStartDate().trim().isEmpty() ||
            lr.getEndDate() == null || lr.getEndDate().trim().isEmpty() ||
            lr.getNumberOfDays() <= 0) {
            return false;
         }
       
       for (LeaveRequest existLeaveReq : leaveRequestList) {
         if (existLeaveReq.getRequestId().equalsIgnoreCase(lr.getRequestId().trim())) {
            return false;
         }
       }
       
       if (employeeManager != null) {
         Employee empMngr = employeeManager.searchEmployeeById(lr.getEmployeeId());
            if (empMngr == null || calculateLeaveBalance(empMngr) < lr.getNumberOfDays()) {
               return false;
            }
        }

        if (lr.getRequestStatus() == null || lr.getRequestStatus().trim().isEmpty()) {
         lr.setRequestStatus("PENDING");
        }

        leaveRequestList.add(lr);
        return true;
        }
        
        public boolean approveLeaveRequest(String requestId) {
         if (requestId == null || requestId.trim().isEmpty()) {
            return false;
        }

        for (LeaveRequest lr : leaveRequestList) {
         if (lr.getRequestId().equalsIgnoreCase(requestId.trim())) {
            if (!lr.getRequestStatus().equalsIgnoreCase("PENDING")) {
               return false;
            }

                if (employeeManager != null) {
                  Employee empMngr = employeeManager.searchEmployeeById(lr.getEmployeeId());
                     if (empMngr == null || calculateLeaveBalance(empMngr) < lr.getNumberOfDays()) {
                        return false;
                     }
                    empMngr.setUsedLeaveCredits(empMngr.getUsedLeaveCredits() + lr.getNumberOfDays());
                }

                lr.setRequestStatus("APPROVED");
                return true;
            }
        }
        return false;
        }
        
        public boolean rejectLeaveRequest(String requestId) {
        if (requestId == null || requestId.trim().isEmpty()) {
            return false;
        }

        for (LeaveRequest lr : leaveRequestList) {
            if (lr.getRequestId().equalsIgnoreCase(requestId.trim())) {
                if (!lr.getRequestStatus().equalsIgnoreCase("PENDING")) {
                    return false;
                }
                lr.setRequestStatus("REJECTED");
                return true;
            }
        }
        return false;
        }
        
        public List<LeaveRequest> getAllLeaveRequests() {
            return new ArrayList<>(leaveRequestList);
        }
        
       public String generateLeaveSummary() {
         if(leaveRequestList.isEmpty()) {
            return "No Leave Requests found........";
         }
         
         int totalLR = leaveRequestList.size();
         int pending = 0;
         int approved = 0;
         int rejected = 0;
         
         for (LeaveRequest lr : leaveRequestList) {
            if (lr.getRequestStatus().equalsIgnoreCase("Approved")) {
                approved++;
            } else if (lr.getRequestStatus().equalsIgnoreCase("Rejected")) {
                rejected++;
            } else {
                pending++;
            }
         }
         
         StringBuilder leaverequestSummary = new StringBuilder();
            leaverequestSummary.append("--== Leave Request Summary ==--\n");
            leaverequestSummary.append("Total Number of Requests: ").append(totalLR).append("\n");
            leaverequestSummary.append("Pending Approval: ").append(pending).append("\n");
            leaverequestSummary.append("Approved Approvals: ").append(approved).append("\n");
            leaverequestSummary.append("Rejected Apporvals: ").append(rejected).append("\n");
               return leaverequestSummary.toString();
      }
      
      public int calculateLeaveBalance(Employee emp) {
        if (emp == null) {
            return 0;
        }
        int remaining = emp.getTotalLeaveCredits() - emp.getUsedLeaveCredits();
        return Math.max(0, remaining);
      }
       
       
}
