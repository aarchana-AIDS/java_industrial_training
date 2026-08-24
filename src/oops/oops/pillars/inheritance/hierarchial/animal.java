package oops.oops.pillars.inheritance.hierarchial;

public class animal {
    void eat() {
        System.out.println("Eating...");
    }
}
class cat extends animal{
    void meow(){
        System.out.println("meowing...");
    }
}
class Dog extends animal {
    void bark() {
        System.out.println("barking...");
    }
}
class DriverCode{
    public static void main(String[] args){
        animal a=new animal();
        cat c=new cat();
        Dog d=new Dog();
        a.eat();
        c.meow();
        d.bark();
    }
}
