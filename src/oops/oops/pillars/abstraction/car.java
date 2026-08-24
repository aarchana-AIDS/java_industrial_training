package oops.oops.pillars.abstraction;

public class car {
    void start(){
        System.out.println("car starts");
    }
    void brake(){
        System.out.println("car stops");
    }
}
class BMW extends car{
    void start(){
        System.out.println("BMW starts with a button");
    }
}
class Toyota extends car{
    void start(){
        System.out.println("Toyota starts with a key");
    }
}
class DriverCode{
    public static void main(String[] args) {
        car c1=new BMW();
        c1.start();
        c1.brake();

        car c2=new Toyota();
        c2.start();
        c2.brake();


    }
}
