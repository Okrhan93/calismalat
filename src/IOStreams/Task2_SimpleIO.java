package IOStreams;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Task2_SimpleIO {
    public static void main(String[] args) throws IOException {
        String FileAdi = "hekaye.txt";
        try (FileWriter fw = new FileWriter(FileAdi)) {
            fw.write("Salam Dunya\n");
            fw.write("Men Orxanam\n");
            fw.write("yaxwisiz?");
        }
            int i ;
            try (FileReader fr = new FileReader(FileAdi)) {
                fr.read();
                while ((i=fr.read())!=-1){
                    System.out.print(i+ " ");
                }



            }




        }




    }
