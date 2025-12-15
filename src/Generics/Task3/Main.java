package Generics.Task3;

public class Main {
    public static void main(String[] args) {
        Box<String> str = new Box<>();
        Box<Integer>inr = new Box<>();
        str.setItems("Salam");
        inr.setItems(1223);
        System.out.println(inr.getItems());
        System.out.println(str.getItems());
    }

}
