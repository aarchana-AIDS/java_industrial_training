package oops.oops.pillars.inheritance.single.java;

public class animal {
    void eat(){
        System.out.println("Eating...");
    }
}
class Dog extends animal{
    void bark(){
        System.out.println("Barking...");
    }
}
class DrivecCode{
public static void main(String[] args) {
    animal a = new animal();
    Dog d = new Dog();
    a.eat();
    d.bark();
    d.eat();
    }
}