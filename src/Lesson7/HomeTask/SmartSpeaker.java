package Lesson7.HomeTask;

public class SmartSpeaker extends SmartDevice {

    public SmartSpeaker(String brand, String model) {
        super(brand, model);
    }

    void playMusic(){
        System.out.println("Musiqi oxuyur.......");

    }

    @Override
    void connecToWifi() {
        super.connecToWifi();
        System.out.println("Speaker vezifesin icra edir");
    }

    @Override
    void discoonect() {
        super.discoonect();
        System.out.println("speaker qurgudan ayrildi");
    }
}
