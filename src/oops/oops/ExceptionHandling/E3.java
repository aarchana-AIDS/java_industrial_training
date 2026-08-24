package oops.oops.ExceptionHandling;

public class E3 {
    public static void main(String[] args) {
        int age=20;
        if(age>=18) {
            System.out.println("Eligible - Access granted!");
        }else{
            throw new RuntimeException("Not Eligible - Access Denied!");

        }
    }
}
