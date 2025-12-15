package Lesson7.HomeTask;

public class Main {
    public static void main(String[] args) {

    SmartWatch watch = new SmartWatch("Samsung","Note20");
    SmartFridge fridge = new SmartFridge("Toshiba","FC34",0.1);
    SmartSpeaker speaker =  new SmartSpeaker("JBL","C45");


    watch.connecToWifi();
    fridge.connecToWifi();
    speaker.connecToWifi();

    System.out.println("------------------\n");

    watch.discoonect();
    speaker.discoonect();
    fridge.discoonect();

    System.out.println("-------------------\n");


    watch.trackHeartRate();
    fridge.showTemprature();
    speaker.playMusic();



    }

}
