package oops.oops.attributes.withatrributes;

public class car {
    //attributes-instance variables
    String brand;
    int manuDate;
    car(String b,int mDate){
        brand=b;
        manuDate=mDate;
    }
    void printDetail(){
        System.out.println("car brand:"+brand);
        System.out.println("car manuDate:"+manuDate);
    }
    public static void main(String[] args){
        car c1=new car("BMW",2000);
        car c2=new car("Audi",1995);
        c1.printDetail();
        c2.printDetail();


    }
}
