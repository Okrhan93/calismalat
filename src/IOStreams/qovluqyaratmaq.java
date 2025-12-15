package IOStreams;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class qovluqyaratmaq {
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);
        System.out.print("Fayl adını daxil et: ");
        String name = sc.nextLine();

        File file = new File("C:/Users/SPS.Weighbridge/Desktop/" + name);

        if (!file.exists()) {
            file.createNewFile();
            System.out.println("Fayl yaradıldı.");
        } else {
            System.out.println("Fayl artıq mövcuddur.");
            System.out.println("Ölçü: " + file.length() + " bayt");
        }

        sc.close();
    }
}



//        try {
//            if (!folder.exists()){
//                folder.mkdir();
//                System.out.println("Qovluq yaradildi");
//            }else {
//                System.out.println("Qovluq artiq movcuddur");
//            }
//            try {
//
//                if (!file.exists()) {
//                    file.createNewFile();
//                    System.out.println("File yaradildi");
//
//                } else {
//                    System.out.println("File movcuddur");
//                }
//            }catch (IOException e){
//                e.printStackTrace();
//            }
//
//
//
//        }catch (Exception e){
//            System.out.println(e);
//        }
//


