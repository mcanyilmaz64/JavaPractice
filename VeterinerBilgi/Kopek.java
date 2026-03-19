package VeterinerBilgi;

public class Kopek extends Hayvan {

    private String tur;
    private String cins;
    private int asiSayisi;

    public Kopek(Boolean kayitli, String dogumTarihi,int _asiSayisi,String cins) {
        super(kayitli, dogumTarihi);
        tur = "kopek";
        asiSayisi=_asiSayisi;
        this.cins = cins;
    }


    @Override
    void bilgileriGoster() {
        System.out.println(toString()+super.toString());

    }
    @Override
    public String toString() {
        return "Kopek{" +
                "tur='" + tur + '\'' +
                ", cins='" + cins + '\'' +
                ", asiSayisi=" + asiSayisi +
                '}';
    }
}
