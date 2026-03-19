package TelevizyonProjesi;

public class HaberKanali extends Kanallar{

    private String haberTuru;

    public HaberKanali(String adi, int kanalNo ,String tur) {
        super(adi, kanalNo);
        this.haberTuru = tur;
    }
}
