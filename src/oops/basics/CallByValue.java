package oops.basics;

public class CallByValue {
    static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        System.out.println("Inside swap: a=+a");
        System.out.println("Inside swap: b=+b");
    }

    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        swap(a, b);

        System.out.println("After swap: a=+a");
        System.out.println("After swap: a=+a");
    }
}

