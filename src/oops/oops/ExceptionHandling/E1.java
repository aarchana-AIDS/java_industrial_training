package oops.oops.ExceptionHandling;

public class E1 {
    public static void main(String[] args) {
        int i, j, k = 0;
        i = 10;
        j = 0;
        try {
            k = i / j;
            int[] arr = {1, 2, 3, 4, 5};
            System.out.println(arr[10]);
        } catch (ArithmeticException e) {
            System.out.println("cant divide by zero");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("wrong index handled e");
        } finally {
            System.out.println("This will execute no matter what");
        }
        System.out.println("hello");
    }static{
        System.out.println("Execution starts");
    }
}
