package Generics.Task2;

import java.util.List;

public class PrinterService {
    public void printAll(List<?> items) {
        for (Object item : items) {
            System.out.println(item);
        }
    }
}
