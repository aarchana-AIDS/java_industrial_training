package oops.basics;

public class Recursion {
    static void function(int n){
        System.out.println("n");
        function(n+1);
    }
    public static void main(String[] args){
        function(10);
    }
}
