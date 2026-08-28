package oops.WrapperClasses;

public class WrapperDemo1 {
    public static void main(String[] args) {
        int x=10;
        Integer obj=new Integer(x);  //manual boxing
        System.out.println("Primitive val:"+x);
        System.out.println("Object val:"+obj);
    }
}
