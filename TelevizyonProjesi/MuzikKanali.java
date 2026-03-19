package TelevizyonProjesi;

public class MuzikKanali extends Kanallar{

    private String muzikTuru;

    public MuzikKanali(String adi, int kanalNo, String tur) {
        super(adi, kanalNo);
        this.muzikTuru = tur;
    }

}
