package udemyApp;

public class Ders {

    private int dersNo;
    private String dersBaslik;

    public int getDersNo() {
        return dersNo;
    }

    public String getDersBaslik() {
        return dersBaslik;
    }

    private double dakika;

    public Ders(int dersNo, String dersBaslik, double dakika) {
        this.dersNo = dersNo;
        this.dersBaslik = dersBaslik;
        this.dakika = dakika;
    }

    public double getDakika() {
        return dakika;
    }

    @Override
    public String toString() {
        return "Ders{" +
                "dersBaslik='" + dersBaslik + '\'' +
                ", dakika=" + dakika +
                ", dersNo=" + dersNo +
                '}';
    }
}
