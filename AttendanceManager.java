import java.util.*;

   public class AttendanceManager {
   
   private List<Attendance> attendanceList;
   
   public AttendanceManager() {
         this.attendanceList = new ArrayList<>();
      }
   
   public boolean recordAttendance(Attendance a) {
         if(a == null){
            return false;
         }
         
         if(a.getAttendanceId() == null || a.getAttendanceId().trim().isEmpty() ||
            a.getEmployeeId() == null || a.getEmployeeId().trim().isEmpty() ||
            a.getAttendanceDate() == null || a.getAttendanceDate().trim().isEmpty() ||
            a.getTimeIn() == null || a.getTimeIn().trim().isEmpty()) {
            return false;
         }
         
         for(Attendance attendanceExist : attendanceList) {
            if(attendanceExist.getAttendanceId().equalsIgnoreCase(a.getAttendanceId().trim())) {
               return false;
            }
         }
         attendanceList.add(a);
         return true;
      }
      
   public List<Attendance> searchAttendanceByEmployeeId(String id) {
         List<Attendance> result = new ArrayList<>();
            if(id == null || id.trim().isEmpty()){
               return result;
            }
            
            for(Attendance a : attendanceList) {
               if(a.getEmployeeId().equalsIgnoreCase(id.trim())) {
                  result.add(a);
               }
            }
            return result;
      }
   
   public List<Attendance> getAllAttendance() {
         return new ArrayList<>(attendanceList);
      }
      
   public String generateAttendanceSummary() {
         if(attendanceList.isEmpty()) {
            return "No Attendance Records found........";
         }
         
         int totalRec = attendanceList.size();
         int compCount = 0;
         int incompCount = 0;
         
         for(Attendance a : attendanceList) {
            if (a.getTimeOut() != null && !a.getTimeOut().trim().isEmpty()) {
                compCount++;
            } else {
                incompCount++;
            }
         }
         
         StringBuilder attendanceSummary = new StringBuilder();
            attendanceSummary.append("--== Attendance Summary ==--\n");
            attendanceSummary.append("Records in total: ").append(totalRec).append("\n");
            attendanceSummary.append("Timed Out: ").append(compCount).append("\n");
            attendanceSummary.append("Missing Time-Outs: ").append(incompCount).append("\n");
               return attendanceSummary.toString();
   }
}
