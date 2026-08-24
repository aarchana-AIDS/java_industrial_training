package oops.pillars.encapsulation;

public class Employee {
    private String empName;
    private int empId;
     Employee(String empName,int empId) {
         this.empName = empName;
         this.empId = empId;
     }
     String getEmpName(){
         return empName;
     }
     int getEmpId(){
         return empId;
    }
    void setEmpName(String empName){
         this.empName=empName;
    }
    void setEmpId(int empId){
         this.empId=empId;
    }
     void printDetail(){
         System.out.println("Employee name:"+this.empName);
         System.out.println("Employee Id:"+this.empId);
     }
}
class DriverCode{
    public static void main(String[] args){
        Employee emp1=new Employee("archana",101);
        System.out.println(emp1.getEmpName());
        System.out.println(emp1.getEmpId());
        emp1.setEmpName("Ashokan");
        emp1.printDetail();
    }
}

