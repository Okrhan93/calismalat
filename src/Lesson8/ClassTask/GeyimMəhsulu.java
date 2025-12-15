package Lesson8.ClassTask;

public class GeyimMəhsulu extends  Product implements EndirimTetbiqEdilebilen {

    private String olcu;

    public GeyimMəhsulu(String ad, double qiymet, int stok, String olcu) {
        super(ad, qiymet, stok);
        this.olcu = olcu;
    }

    public String getOlcu() {
        return olcu;
    }

    public void setOlcu(String olcu) {
        this.olcu = olcu;
    }

    @Override
    public void məlumatGöstər() {
        super.məlumatGöstər();
        System.out.println("Olcu "+ olcu);
    }

    @Override
    public double endirimHesabla(double endirimFaizi) {
        return getQiymet() - (getQiymet() * endirimFaizi);
    }
}
