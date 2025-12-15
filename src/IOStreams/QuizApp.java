package IOStreams;

import java.util.Scanner;

public class QuizApp {
    public static void main(String[] args) {

        // 1. Scanner obyektini yarat
        Scanner scanner = new Scanner(System.in);

        // 2. Sualları və cavab variantlarını 2D array-də saxla
                String[][] suallar = {
                {"1) Yer kürəsi neçə planetdən biridir?", "C", "A) 7", "B) 8", "C) 9"},
                {"2) Su kimyəvi olaraq nədir?", "A", "A) H2O", "B) CO2", "C) O2"},
                {"3) İşığın sürəti təxminən nə qədərdir?", "B", "A) 150.000 km/s", "B) 300.000 km/s", "C) 1.000.000 km/s"},
                {"4) Elektronu kəşf edən alim kimdir?", "A", "A) J.J. Thomson", "B) Newton", "C) Einstein"},
                {"5) Bitkilərdə fotosintez üçün əsas lazım olan maddə hansıdır?", "C", "A) Azot", "B) Su", "C) Günəş işığı"}
        };


        // 3. Hansı suala gəldiyini izləmək üçün dəyişən yaradın
        int sualIndeksi = 0;

        // 4. Bütün suallar bitənə qədər while dövrü
        while (sualIndeksi < suallar.length) {

            // 5. Hazırkı sualı və düzgün cavabı dəyişənlərə çıxar
            String sual = suallar[sualIndeksi][0];
            String duzgunCavab = suallar[sualIndeksi][1];

            boolean cavabDuzdur; // 9-cu addımdakı do-while üçün boolean dəyişən

            // 6. İstifadəçi düzgün cavab verənə qədər do-while dövrü
            do {
                cavabDuzdur = false;

                // 7. Sualı və cavab variantlarını çap et
                System.out.println("\nSual: " + sual);
                for (int i = 2; i < suallar[sualIndeksi].length; i++) {
                    System.out.println(suallar[sualIndeksi][i]);
                }

                // 8. İstifadəçidən cavab al (böyük hərflə müqayisə üçün toUpperCase())
                System.out.print("Cavabınız: ");
                String cavab = scanner.nextLine().toUpperCase();

                // 9. Düzgünlüyü yoxla
                if (cavab.equals(duzgunCavab)) {
                    System.out.println("Düzgün cavab!");
                    cavabDuzdur = true;
                } else {
                    System.out.println("Səhv cavab. Yenidən cəhd edin.");
                }

            } while (!cavabDuzdur);

            // 10. Növbəti suala keç
            sualIndeksi++;
        }

        // 11. Bütün suallar bitəndə yekun mesaj ver və scanneri bağla
        System.out.println("\nTəbriklər! Bütün sualları cavablandırdınız.");
        scanner.close();
    }
}
