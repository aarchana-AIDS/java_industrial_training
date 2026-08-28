package oops.Strings;

public class Demo1 {
    public static void main(String[] args) {
        String s1="Archana";
        String s2="Archana";
        String s3=new String("Archana");
        System.out.println(s1=s2); //true
        System.out.println(s1==s3);  //false
    }
}
