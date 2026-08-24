package oops.oops.copyconstructor;

public class student {
    String name;
    int rollNo;

    // Parameterized constructor
    student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    // Copy constructor
    student(student s1) {
        this.name = s1.name;
        this.rollNo = s1.rollNo;
    }

    public static void main(String[] args) {

        student s1 = new student("Ashank", 10);
        student s2 = new student(s1);

        System.out.println(s1 == s2);
    }
}