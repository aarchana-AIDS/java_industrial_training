package oops.oops.pillars.inheritance.single.java;

public class person {
    String Fname;
    String Lname;
    person(String Fname,String Lname){
        this.Fname=Fname;
        this.Lname=Lname;
    }
}
class Student extends person{
    int rollNo;
    Student(String Fname,String Lname,int rollNo){
        super(Fname,Lname);
        this.rollNo=rollNo;

    }
}
class DriverCode{
    public static void main(String[] args){
        Student s1=new Student("Archana","A",101);

    }
}
