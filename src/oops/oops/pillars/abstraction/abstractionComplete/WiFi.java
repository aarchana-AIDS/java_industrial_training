package oops.oops.pillars.abstraction.abstractionComplete;

import java.sql.SQLOutput;

public interface WiFi {
    void connect();

}
class Laptop implements WiFi{
    public void connect(){
        System.out.println("Laptop connected to WiFi");
    }
}
class Phone implements WiFi{
    public void connect(){
        System.out.println("Phone connected to WiFi");
    }

}
