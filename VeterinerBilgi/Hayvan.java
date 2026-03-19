package VeterinerBilgi;

public abstract class Hayvan {

    private String dogumTarihi ;
    private Boolean kayitli;


    public Hayvan(Boolean kayitli, String dogumTarihi) {
        this.kayitli = kayitli;
        this.dogumTarihi = dogumTarihi;
    }

    public String getDogumTarihi() {
        return dogumTarihi;
    }

    public Boolean getKayitli() {
        return kayitli;
    }

    public void setDogumTarihi(String dogumTarihi) {
        this.dogumTarihi = dogumTarihi;
    }

    public void setKayitli(Boolean kayitli) {
        this.kayitli = kayitli;
    }
    abstract void bilgileriGoster();

    @Override
    public String toString() {
        return "Hayvan{" +
                "dogumTarihi='" + dogumTarihi + '\'' +
                ", kayitli=" + kayitli +
                '}';
    }
}
