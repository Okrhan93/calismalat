package Lesson8.ClassTask;

public class Sifaris {


    public void sifarisYarat(Product mehsul, int miqdar) {

        if (mehsul.getStok() < miqdar) {
            System.out.println("Xeta " + mehsul.getAd() + " məhsulundan kifayət qədər stok yoxdur.");

        } else {
            mehsul.setStok(mehsul.getStok() - miqdar);
            System.out.println("Sifaris qebul edildi :" + miqdar + "eded " + mehsul.getAd());
        }

    }

    public double UmumiqiymetiHesabla(EndirimTetbiqEdilebilen product, int miqdar, double endirimFaizi) {

        double endrimQiymeti = product.endirimHesabla(endirimFaizi);
        return endrimQiymeti * miqdar;
    }
}



