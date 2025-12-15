package Lesson7.HomeTask;

public class SmartDevice {
    String brand;
    String  model;
    Boolean isOnline;

    public SmartDevice(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.isOnline = false;

    }
    void connecToWifi(){
        System.out.println(brand + model +"  wifiye qosuldu");
        isOnline = true;
    }
    void discoonect(){
        System.out.println(brand + model +"  wifiye ayrildi");
        isOnline = false;

    }

}
