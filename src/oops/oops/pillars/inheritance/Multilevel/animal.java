package oops.oops.pillars.inheritance.Multilevel;

public class animal {
    void eat(){
        System.out.println("Eating...");
    }
}
class Dog extends animal {
    void bark(){
        System.out.println("Barking...");
    }
}
class Puppy extends Dog{
    void crying(){
        System.out.println("crying...");
    }
}
class Drivercode{
    public static void main(String[] args){
        animal a=new animal();
        Dog d=new Dog();
        Puppy P=new Puppy();
        a.eat();
        d.bark();
        d.eat();

    }

        }