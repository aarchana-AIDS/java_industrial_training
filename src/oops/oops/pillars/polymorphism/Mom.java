package oops.oops.pillars.polymorphism;

public class Mom {
    void cook(){
        System.out.println("Indian");
    }
}
class Daughter extends Mom{
    void cook(){
        System.out.println("chinese");
    }
}

class DriveCode{
    public static void main(String[] args) {
        Mom m=new Mom();
        Daughter d=new Daughter();
    }
}