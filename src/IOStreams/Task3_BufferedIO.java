package IOStreams;

import java.io.*;

public class Task3_BufferedIO {
    public static void main(String[] args) throws IOException {
        String FileAdi = "SON";
        try (BufferedWriter bfr = new BufferedWriter(new FileWriter("SON"))) {
            bfr.write("learning");
            bfr.newLine();
            bfr.write("java");
            bfr.newLine();
            bfr.write("programming");
        }
        String line;
        int LineNumber = 1;

        try (BufferedReader br = new BufferedReader(new FileReader(FileAdi))) {
            while((line = br.readLine())!=null){

                System.out.println(LineNumber + ". " + line);
                LineNumber++;

            }
        }
    }
}

