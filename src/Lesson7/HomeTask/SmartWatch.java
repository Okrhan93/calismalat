package Lesson7.HomeTask;

public class SmartWatch extends SmartDevice{

    public SmartWatch(String brand, String model) {
        super(brand, model);
    }

    void trackHeartRate(){
        System.out.println(" Ürək döyüntüləri izlənilir...");

    }

    @Override
    void connecToWifi() {
        super.connecToWifi();
        System.out.println("Cihaz wifiye qosulur....");
    }

    @Override
    void discoonect() {
        super.discoonect();
        System.out.println("Cihaz qurgudan ayrilir....");
    }
}
