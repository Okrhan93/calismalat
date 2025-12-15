package Lesson8.ClassTask;

public class Product  {
    private String ad;
    private double qiymet;
    private int stok;

    public Product(String ad, double qiymet, int stok) {
        this.ad = ad;
        this.qiymet = qiymet;
        this.stok = stok;
    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public double getQiymet() {
        return qiymet;
    }

    public void setQiymet(double yeniQiymet) {
        this.qiymet = yeniQiymet;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public void məlumatGöstər(){
        System.out.println("Ad "+ ad);
        System.out.println("AZN "+ qiymet);
        System.out.println("EDed "+stok);
    }


    }

