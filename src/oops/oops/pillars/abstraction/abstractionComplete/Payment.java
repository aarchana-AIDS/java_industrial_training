package oops.oops.pillars.abstraction.abstractionComplete;

public interface Payment {
    void pay();

    default void refund(){
        System.out.println("refund");
    }
}
class UPI implements Payment{
    public void pay(){
        System.out.println("Payment through UPI");
    }
}
class CreditCard implements Payment{
    public void pay(){
        System.out.println("Paying through CreditCard");
    }
    public void refund(){
        System.out.println("Refund");
    }
}
class Cash implements Payment{
    public void pay(){
        System.out.println("Paying through Cash");
    }
}
class DriverCode{
    public static void main(String[] args) {
        UPI upi=new UPI();
        upi.pay();
    }
}