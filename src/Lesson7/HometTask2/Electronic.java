package Lesson7.HometTask2;

public class Electronic extends Product {


    String brand;

    public Electronic(String brand,String name, double price) {
        super(name, price);
        this.brand = brand;
    }

    @Override
    public void displayInfo() {
        System.out.println("Brand: "+ brand);
        System.out.println("Name: "+name);
        System.out.println("Price: "+price);

    }
}