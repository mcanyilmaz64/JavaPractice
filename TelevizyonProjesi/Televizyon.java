package TelevizyonProjesi;

import java.util.ArrayList;

public class Televizyon {

   private String marka;
   private String boy ;
   private ArrayList<Kanallar> kanal;
   private boolean acik;
   private int ses;

    public Televizyon(String marka, String boy) {
        this.marka = marka;
        this.boy = boy;
        kanal= new ArrayList<>();
        kanallariOlustur();
        this.acik=false;
        this.ses=10;
    }
    public void sesArttir()
    {
       if(ses<20 && acik ==true)
       {
           ses++;
           System.out.println("Ses seviyesi "+ ses);
       }
       else {

       System.out.println("Ses maksimum seviyeye ulaştı ");
       }

    }
    public void sesAzalt()
    {
        if (ses > 0 && acik == true)
        {
            ses--;
            System.out.println("Ses seviyesi "+ ses);

            System.out.println("-");
        }
        else
        {
            System.out.println("Ses minimum seviyeye ulaştı");
        }

    }
    public void tvAc()
    {
        if (acik == false )
        {
            acik =true;
            System.out.println("Tv açıldı");
        }else {
            System.out.println("Televizyon zaten açık ");
        }
    }

    public void tvKapat()
    {
        if (acik == true )
        {
            acik =false;
            System.out.println("Tv kapandı");
        }else {
            System.out.println("Televizyon zaten kapalı ");
        }
    }
    public void kanalDegistir(int secim){
        if (acik)
        {
            if(secim<=kanal.size())
            {
                System.out.println("Kanal  : " + kanal.get(secim).getAdi());
            }
            else
                System.out.println("Geçersiz Kanal Numarası ");
        }
        else System.out.println("TV Açınız ");


    }

    private void kanallariOlustur() {

        HaberKanali cnn = new HaberKanali("CNN",1,"Genel Haber");
        kanal.add(cnn);
        HaberKanali bein = new HaberKanali("bein",3,"Spor Haber");
        kanal.add(bein);

        MuzikKanali dreamTurk = new MuzikKanali("Dream Turk",2,"Yerli");
        kanal.add(dreamTurk);
        MuzikKanali numberOne = new MuzikKanali("Number One",4,"Yabancı");
        kanal.add(numberOne);

    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public String getBoy() {
        return boy;
    }

    public void setBoy(String boy) {
        this.boy = boy;
    }

    @Override
    public String toString() {
        return " Marka : " + marka + "Boyut : " + boy + " olan tv oluşturuldu. ";
    }
}
