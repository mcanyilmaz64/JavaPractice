package VeterinerBilgi;

public class Kedi extends Hayvan {
    private String tur;
    private String cins;

    public Kedi(Boolean kayitli, String dogumTarihi,String cins) {

        super(kayitli, dogumTarihi);
        tur = "kedi";
        this.cins=cins;
    }

    @Override
    void bilgileriGoster() {
        System.out.println(toString()+super.toString());
    }

    @Override
    public String toString() {
        return "Kedi{" +
                "tur='" + tur + '\'' +
                ", cins='" + cins + '\'' +
                '}';
    }
}
