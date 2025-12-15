package Generics.Task1;

public class MAin {
    public static void main(String[] args) {

        Storage<Phone> PHN = new Storage<>(new Phone("Iphon15"));
        Storage<Food>FOD = new Storage<>(new Food("Pizza"));
        System.out.println(PHN.retrieve());
        System.out.println(FOD.retrieve());

    }
}
