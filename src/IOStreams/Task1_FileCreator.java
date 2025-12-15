package IOStreams;

import javax.swing.plaf.metal.MetalIconFactory;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Task1_FileCreator {
    public static void main(String[] args)  {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Zehmet olmasa file adi daxil edin");
        String name = scanner.nextLine();
        File file = new File("C:/Users/SPS.Weighbridge/Desktop/" + name);

        try {
            if (!file.exists()) {
                file.createNewFile();
                System.out.println("File yaradildi");
            } else {
                System.out.println("File artiq movcudduer");
            }


        } catch (IOException e) {
            System.out.println(e);


        }
        System.out.println(file.length());
    }
}
