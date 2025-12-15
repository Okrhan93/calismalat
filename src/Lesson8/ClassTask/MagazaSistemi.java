package Lesson8.ClassTask;

public class MagazaSistemi {
    public static void main(String[] args) {
        ElektronikMəhsul elektron = new ElektronikMəhsul("Soba",25.99,46,"2 il");
        GeyimMəhsulu geyim = new GeyimMəhsulu("Koynek",15.99,78,"L,M,S");
        Product mesya = new Product("Kitab",8.2,15);


         elektron.məlumatGöstər();
         System.out.println("---------------");

         geyim.məlumatGöstər();
         System.out.println("---------------");
         mesya.məlumatGöstər();
        System.out.println("----------");
        Sifaris sifaris = new Sifaris();
        sifaris.sifarisYarat(elektron,15);
        System.out.println("Sifaris verildi");
        sifaris.UmumiqiymetiHesabla(elektron,15,10.5);
        System.out.println(elektron.getQiymet() +" AZN");
        System.out.println("Sifaris yerine yetirildi");




    }
}
