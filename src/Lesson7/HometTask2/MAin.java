package Lesson7.HometTask2;

public class MAin {
    public static void main(String[] args) {
        Electronic e1 = new Electronic("Samsung","Computer",3299);
        Book b1 = new Book("Cinayet ceza",28.99,"Bilmirem kimov");

        e1.applyDiscount(25);
        e1.displayInfo();
        System.out.println("----------------\n");
        b1.applyDiscount(30);
        b1.displayInfo();





    }
}
