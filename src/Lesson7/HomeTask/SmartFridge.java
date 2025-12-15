package Lesson7.HomeTask;

public class SmartFridge extends SmartDevice{
    double coolongLevel;

    public SmartFridge(String brand, String model, double coolongLevel) {
        super(brand, model);
        this.coolongLevel = coolongLevel;
    }
    void showTemprature(){
        System.out.println("Tempratur derecesi "+coolongLevel);
    }

    @Override
    void connecToWifi() {
        super.discoonect();

        System.out.println(" Soyuducu məhsulların siyahısını sinxronlaşdırır.");

    }

    @Override
    void discoonect() {
        super.discoonect();
        System.out.println(" SmartFridge bağlantını dayandırdı.");

    }
}
