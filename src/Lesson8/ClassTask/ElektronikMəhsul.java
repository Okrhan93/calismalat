package Lesson8.ClassTask;

public class ElektronikMəhsul extends Product implements EndirimTetbiqEdilebilen {

     private String zəmanətMüddəti;

    public ElektronikMəhsul(String ad, double qiymet, int stok, String zəmanətMüddəti) {
        super(ad, qiymet, stok);
        this.zəmanətMüddəti = zəmanətMüddəti;
    }

    public String getZəmanətMüddəti() {
        return zəmanətMüddəti;
    }

    public void setZəmanətMüddəti(String zəmanətMüddəti) {
        this.zəmanətMüddəti = zəmanətMüddəti;
    }

    @Override
    public void məlumatGöstər() {
        super.məlumatGöstər();
        System.out.println("Zemanet muddeti "+zəmanətMüddəti);
    }

    @Override
    public double endirimHesabla(double endirimFaizi) {
        return getQiymet() - (getQiymet() * endirimFaizi);
    }
}
